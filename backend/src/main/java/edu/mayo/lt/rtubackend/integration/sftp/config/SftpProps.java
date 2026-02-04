package edu.mayo.lt.rtubackend.integration.sftp.config;


import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.sftp")
public record SftpProps(
        String host,
        int port,
        String username,
        String password,
        String pattern,
        Remote remote,
        Local local,
        Poll poll,
        Concurrency concurrency
) {
    public record Remote(String inboundDir, String processingDir, String archiveDir, String errorDir) {}
    public record Local(String workDir) {}
    public record Poll(Duration fixedDelay, int maxFilesPerPoll, boolean autoStartup) {
        public Poll {
            if (fixedDelay == null) fixedDelay = Duration.ofMinutes(5);
            if (maxFilesPerPoll <= 0) maxFilesPerPoll = 10;
        }
    }
    public record Concurrency(int corePoolSize, int maxPoolSize, int queueCapacity) {}
}
