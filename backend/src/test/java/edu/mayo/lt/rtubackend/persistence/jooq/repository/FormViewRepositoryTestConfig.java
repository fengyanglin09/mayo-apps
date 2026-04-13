package edu.mayo.lt.rtubackend.persistence.jooq.repository;


import edu.mayo.lt.rtubackend.integration.sftp.config.SftpProps;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Import;
import org.springframework.integration.config.EnableIntegration;

@TestConfiguration
@EnableIntegration
@EnableConfigurationProperties(SftpProps.class)
@Import({
        FormViewJooqRepository.class
})
public class FormViewRepositoryTestConfig {
}
