package edu.mayo.lt.rtubackend.integration.sftp.config;


import edu.mayo.lt.rtubackend.exception.SftpProcessingException;
import edu.mayo.lt.rtubackend.integration.sftp.persistence.InboundFileService;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpFileProcessor;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpOps;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.Pollers;
import org.springframework.messaging.MessageChannel;

import java.io.File;
import java.util.UUID;
@Slf4j
@Configuration
public class SftpIntegrationFlowConfig {

    /**
     * Poll inbound directory, emit each file name (String payload) as a message.
     * Then hand off to executor channel for concurrent processing.
     */
    @Bean
    public IntegrationFlow sftpInboundClaimProcessFlow(
            SftpProps props,
            SftpOps sftpOps,
            @Qualifier("sftpProcessingChannel") MessageChannel sftpProcessingChannel,
            @Qualifier("sftpErrorChannel") MessageChannel sftpErrorChannel,
            InboundFileService inboundFileService,
            SftpFileProcessor processor
    ) {

        log.info("Creating IntegrationFlow bean: sftpInboundClaimProcessFlow; thread={}, classloader={}",
                Thread.currentThread().getName(),
                Thread.currentThread().getContextClassLoader());


        return IntegrationFlow
                .fromSupplier(
                        () -> sftpOps.listFileNames(props.remote().inboundDir()),
                        c -> c
                                .id("sftpInboundPoller")
                                .autoStartup(props.poll().autoStartup())
                                .poller(Pollers.fixedDelay(props.poll().fixedDelay() )
                                .maxMessagesPerPoll(props.poll().maxFilesPerPoll())
//                                                .errorChannel(sftpErrorChannel)
                                ) // supplier returns a list; we will split it
                )
                .split() // List<String> -> individual String messages
                .filter(String.class, name -> {
                    if (name == null) return false;
                    String n = name.toLowerCase();
                    return n.endsWith(".xml") || n.endsWith(".csv");
                })
                .enrichHeaders(h -> h.errorChannel(sftpErrorChannel, true)) // any exception from here down goes to error channel
                .channel(sftpProcessingChannel) // concurrency begins here
                .handle(String.class, (fileName, headers) -> {

                    // ---- Build remote paths ----
                    String inboundDir = props.remote().inboundDir();
                    String processingDir = props.remote().processingDir();
                    String archiveDir = props.remote().archiveDir();
                    String errorDir = props.remote().errorDir();

                    String inboundPath = inboundDir + "/" + fileName;

                    // Unique processing name prevents collisions when filenames repeat
                    String processingName = UUID.randomUUID() + "__." + fileName;
                    String processingPath = processingDir + "/" + processingName;

                    log.info("Processing {} {} {}", inboundDir, processingDir, processingName);


                    // ---- 1) Claim via atomic rename (/inbound -> /processing/unique) ----
                    boolean claimed = sftpOps.tryClaim(inboundPath, processingPath);

                    if (!claimed) {
                        // Someone else got it (or it disappeared). Skip quietly.
                        log.info("Someone already claimed {} {} {}", inboundDir, processingDir, processingName);
                        return null;
                    }

                    log.info("Claimed {} {} {}", inboundDir, processingDir, processingName);

                    // ---- 2) Download claimed remote to unique local path ----
                    File localFile = new File(props.local().workDir(), processingName);


                    String claimedBy = Thread.currentThread().getName(); // or hostname/app instance id

                    try {
                        sftpOps.download(processingPath, localFile);

                        // ---- 3) DB idempotency: try to start processing ----
                        inboundFileService.tryStartProcessing(
                                fileName,
                                processingName,
                                processingPath,
                                claimedBy
                        );

                        // ---- 4) Process local file ----
                        processor.process(localFile);

                        // ----- 5) Move remote claimed file to archive ----
                        sftpOps.moveRemote(processingPath, archiveDir + "/" + processingName);


                        // ---- 6) Mark DB DONE ----
                        inboundFileService.markDone(processingName);

                        log.info("Done processing {} {} {}", processingDir, processingName, processingPath);

                    } catch (Exception ex) {

                        // Best effort: move remote to error
                        log.error("Error processing {} {} {}", processingDir, processingName, processingPath, ex);

                        try {
                            sftpOps.moveRemote(processingPath, errorDir + "/" + processingName);
                        } catch (Exception moveEx) {
                            ex.addSuppressed(moveEx);
                        }

                        // Mark DB FAILED if we have a sha already
                        inboundFileService.markFailed(processingName, truncate(ex.toString(), 4000));


                        throw new SftpProcessingException("Failed processing inbound file=" + fileName +
                                " processingName=" + processingName, ex);

                    } finally {
                        // ---- 7) Delete local temp file (always) ----
                        if (localFile.exists() && !localFile.delete()) {
                            // Prefer a logger; do not fail the flow because cleanup failed
                            log.info("WARN: failed to delete local file: {}", localFile.getAbsolutePath());
                        }
                    }

                    return null;
                })
                .get();
    }

    private static String truncate(String s, int max) {
        if (s == null) return null;
        return s.length() <= max ? s : s.substring(0, max);
    }
}
