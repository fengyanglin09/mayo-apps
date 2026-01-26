//package edu.mayo.lt.rtubackend.integration.sftp;
//
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.integration.dsl.IntegrationFlow;
//import org.springframework.integration.dsl.Pollers;
//import org.springframework.integration.file.FileHeaders;
//import org.springframework.integration.file.filters.AcceptOnceFileListFilter;
//import org.springframework.integration.sftp.filters.SftpSimplePatternFileListFilter;
//import org.springframework.integration.sftp.inbound.SftpInboundFileSynchronizer;
//import org.springframework.integration.sftp.inbound.SftpInboundFileSynchronizingMessageSource;
//import org.springframework.integration.sftp.session.DefaultSftpSessionFactory;
//import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;
//
//import java.io.File;
//
//@Configuration
//@Slf4j
//public class SftpFlowsConfig {
//
//
//
//    /**
//     * how to connect
//     * */
//    @Bean
//    DefaultSftpSessionFactory sftpSessionFactory(SftpProps props) {
//        DefaultSftpSessionFactory factory = new DefaultSftpSessionFactory(true);
//        factory.setHost(props.host());
//        factory.setPort(props.port());
//        factory.setUser(props.username());
//        factory.setPassword(props.password());
//
//        // For production, set known-hosts / host key verification appropriately.
//        // factory.setAllowUnknownKeys(false);
//
//        return factory;
//    }
//
//
//    /**
//     *
//     * SftpRemoteFileTemplate is a utility wrapper around the SFTP session.
//     *
//     * It’s commonly used for remote commands like rename (move), remove, mkdir, exists, etc.
//     *
//     * e.g., SftpArchiver likely uses this template to do session.rename(from, to).
//     *
//     * */
//    @Bean
//    SftpRemoteFileTemplate sftpTemplate(DefaultSftpSessionFactory sf) {
//        return new SftpRemoteFileTemplate(sf);
//    }
//
//
//    /**
//     * synchronize files from remote folder into local folder.
//     * */
//    @Bean
//    SftpInboundFileSynchronizer sftpInboundFileSynchronizer(DefaultSftpSessionFactory sf, SftpProps props) {
//        SftpInboundFileSynchronizer sync = new SftpInboundFileSynchronizer(sf);
//        sync.setRemoteDirectory(props.remote().inboundDir());
//        sync.setFilter(new SftpSimplePatternFileListFilter(props.pattern() == null ? "*" : props.pattern()));
//        sync.setDeleteRemoteFiles(false); // we archive explicitly AFTER successful processing
//        return sync;
//    }
//
//
//    /**
//     * turn downloaded files into messages
//     * */
//    @Bean
//    SftpInboundFileSynchronizingMessageSource sftpMessageSource(
//            SftpInboundFileSynchronizer synchronizer,
//            SftpProps props
//    ) {
//        var source = new SftpInboundFileSynchronizingMessageSource(synchronizer);
//        source.setLocalDirectory(new File(props.local().workDir()));
//        source.setAutoCreateLocalDirectory(true);
//
//        // Avoid emitting the same LOCAL file repeatedly (basic in-memory “accept once”)
//        source.setLocalFilter(new AcceptOnceFileListFilter<>());
//
//        // Optional: limit files fetched per poll (remote fetch control is also supported by the adapter)
//         source.setMaxFetchSize(props.poll().maxMessagesPerPoll());
//
//        return source;
//    }
//
//
//    /**
//     * the actual scheduled pipeline
//     * */
//    @Bean
//    IntegrationFlow sftpInboundFlow(
//            SftpInboundFileSynchronizingMessageSource source,
//            SftpFileProcessor processor,
//            SftpArchiver archiver,
//            SftpProps props
//    ) {
//        return IntegrationFlow
//                .from(source, c -> c.poller(
//                        Pollers.fixedDelay(props.poll().fixedDelay())
//                                .maxMessagesPerPoll(props.poll().maxMessagesPerPoll())
//                ))
//                .handle(File.class, (file, headers) -> {
//
//                    String remoteDir  = (String) headers.get(FileHeaders.REMOTE_DIRECTORY);
//                    String remoteFile = (String) headers.get(FileHeaders.REMOTE_FILE);
//                    String remotePath = remoteDir + "/" + remoteFile;
//
//                    try {
//                        processor.process(file); // can throw Exception
//
//                        // archive on success
//                        safeMove(archiver,
//                                remotePath,
//                                props.remote().archiveDir() + "/" + remoteFile);
//
//                    } catch (Exception ex) {
//
//                        // move to error folder (don’t let it hide original failure)
//                        try {
//                            safeMove(archiver,
//                                    remotePath,
//                                    props.remote().errorDir() + "/" + remoteFile);
//                        } catch (RuntimeException moveEx) {
//                            ex.addSuppressed(moveEx);
//                        }
//
//                        // MUST throw runtime exception from lambda
//                        throw new RuntimeException("Failed processing " + file.getName(), ex);
//                    } finally {
//                        // ✅ always cleanup local file
//                        try {
//                            if (file.exists() && !file.delete()) {
//                                log.warn("Failed deleting local temp file " + file.getAbsolutePath());
//                            }
//                        } catch (Exception ignore) {
//                            // don’t fail the flow because cleanup failed
//                        }
//                    }
//
//
//                    return null;
//                })
//                .get();
//    }
//
//    /** Wrap remote move so it never throws checked exceptions */
//    private static void safeMove(SftpArchiver archiver, String from, String to) {
//        try {
//            archiver.moveRemote(from, to);
//        } catch (Exception e) {
//            throw new RuntimeException("Failed moving remote file from " + from + " to " + to, e);
//        }
//    }
//
//
//}
