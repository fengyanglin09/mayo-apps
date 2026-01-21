package edu.mayo.lt.rtubackend.integration.sftp;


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
        Poll poll
) {
    public record Remote(String inboundDir, String archiveDir, String errorDir) {}
    public record Local(String workDir) {}
    public record Poll(Duration fixedDelay, int maxMessagesPerPoll) {}
}
