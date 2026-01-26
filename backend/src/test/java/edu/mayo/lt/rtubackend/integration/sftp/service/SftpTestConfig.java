package edu.mayo.lt.rtubackend.integration.sftp.service;


import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import edu.mayo.lt.rtubackend.integration.sftp.config.SftpSessionConfig;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.integration.config.EnableIntegration;

@TestConfiguration
@EnableIntegration
@EnableConfigurationProperties(SftpProps.class)
@Import({
        SftpSessionConfig.class,   // provides DefaultSftpSessionFactory + SftpRemoteFileTemplate
        SftpOps.class              // your service
})
public class SftpTestConfig {
}
