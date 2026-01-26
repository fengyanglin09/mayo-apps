package edu.mayo.lt.rtubackend.integration.sftp.config;


import edu.mayo.lt.rtubackend.integration.sftp.persistence.InboundFileService;
import edu.mayo.lt.rtubackend.integration.sftp.service.HashingService;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpFileProcessor;
import edu.mayo.lt.rtubackend.integration.sftp.service.SftpOps;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.Pollers;
import org.springframework.messaging.MessageChannel;

import java.io.File;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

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
            MessageChannel sftpProcessingChannel,
            HashingService hashingService,
            InboundFileService inboundFileService,
            SftpFileProcessor processor
    ) {
        return IntegrationFlow
                .fromSupplier(
                        () -> sftpOps.listFileNames(props.remote().inboundDir()),
                        c -> c
                                .id("sftpInboundPoller")
                                .autoStartup(props.poll().autoStartup())
                                .poller(Pollers.fixedDelay(props.poll().fixedDelaySeconds() )
                                .maxMessagesPerPoll(1)) // supplier returns a list; we will split it
                )
                .split() // List<String> -> individual String messages
                .channel(sftpProcessingChannel) // concurrency begins here
                .handle(String.class, (fileName, headers) -> {

                    // ---- Build remote paths ----
                    String inboundDir = props.remote().inboundDir();
                    String processingDir = props.remote().processingDir();
                    String archiveDir = props.remote().archiveDir();
                    String errorDir = props.remote().errorDir();

                    String inboundPath = inboundDir + "/" + fileName;

                    // Unique processing name prevents collisions when filenames repeat
                    String processingName = fileName + ".__" + UUID.randomUUID();
                    String processingPath = processingDir + "/" + processingName;

                    // ---- 1) Claim via atomic rename (/inbound -> /processing/unique) ----
                    boolean claimed = sftpOps.tryClaim(inboundPath, processingPath);
                    if (!claimed) {
                        // Someone else got it (or it disappeared). Skip quietly.
                        return null;
                    }

                    // ---- 2) Download claimed remote to unique local path ----
                    File localFile = new File(props.local().workDir(), processingName);

                    String sha256 = null;
                    String claimedBy = Thread.currentThread().getName(); // or hostname/app instance id
                    try {
                        sftpOps.download(processingPath, localFile);

                        // ---- 3) Compute SHA-256 for idempotency ----
                        sha256 = hashingService.sha256Hex(localFile.toPath());

                        // ---- 4) DB idempotency: try to start processing ----
                        boolean weOwnThisContent = inboundFileService.tryStartProcessing(
                                sha256,
                                fileName,
                                processingName,
                                processingPath,
                                claimedBy
                        );

                        if (!weOwnThisContent) {
                            // This exact content was already processed (or is currently processing).
                            // Decide what you want:
                            // Option A: archive it anyway to keep inbound clean:
                            sftpOps.moveRemote(processingPath, archiveDir + "/" + processingName);
                            return null;
                        }

                        // ---- 5) Process local file ----
                        processor.process(localFile);

                        // ---- 6) Move remote claimed file to archive ----
                        sftpOps.moveRemote(processingPath, archiveDir + "/" + processingName);

                        // ---- 7) Mark DB DONE ----
                        inboundFileService.markDone(sha256);

                    } catch (Exception ex) {

                        // Best effort: move remote to error
                        try {
                            sftpOps.moveRemote(processingPath, errorDir + "/" + processingName);
                        } catch (Exception moveEx) {
                            ex.addSuppressed(moveEx);
                        }

                        // Mark DB FAILED if we have a sha already
                        if (sha256 != null) {
                            inboundFileService.markFailed(sha256, truncate(ex.toString(), 4000));
                        }

                        throw new RuntimeException("Failed processing inbound file=" + fileName +
                                " processingName=" + processingName, ex);

                    } finally {
                        // ---- 8) Delete local temp file (always) ----
                        if (localFile.exists() && !localFile.delete()) {
                            // Prefer a logger; do not fail the flow because cleanup failed
                            System.out.println("WARN: failed to delete local file: " + localFile.getAbsolutePath());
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
