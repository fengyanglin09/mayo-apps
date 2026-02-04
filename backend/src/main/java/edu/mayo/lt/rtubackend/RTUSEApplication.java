package edu.mayo.lt.rtubackend;

import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.integration.config.EnableIntegration;

@SpringBootApplication
@ConfigurationPropertiesScan
@EnableIntegration
public class RTUSEApplication extends SpringBootServletInitializer { // 1. Add this extension

    // 2. Add this method for WAR deployment
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(RTUSEApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(RTUSEApplication.class, args);
    }
}
