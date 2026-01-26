package edu.mayo.lt.rtubackend;

import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.integration.config.EnableIntegration;

@SpringBootApplication
@EnableConfigurationProperties(SftpProps.class)
@EnableIntegration
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

}
