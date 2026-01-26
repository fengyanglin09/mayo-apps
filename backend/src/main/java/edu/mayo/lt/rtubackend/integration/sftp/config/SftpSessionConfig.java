package edu.mayo.lt.rtubackend.integration.sftp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.sftp.session.DefaultSftpSessionFactory;
import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;

@Configuration
public class SftpSessionConfig {

    @Bean
    public DefaultSftpSessionFactory sftpSessionFactory(SftpProps props) {
        DefaultSftpSessionFactory factory = new DefaultSftpSessionFactory(true); // allowUnknownKeys=true (dev-friendly)
        factory.setHost(props.host());
        factory.setPort(props.port());
        factory.setUser(props.username());
        factory.setPassword(props.password());

        // For prod, configure known-hosts / host key verification appropriately.
        // factory.setAllowUnknownKeys(false);

        return factory;
    }

    @Bean
    public SftpRemoteFileTemplate sftpTemplate(DefaultSftpSessionFactory sf) {
        return new SftpRemoteFileTemplate(sf);
    }
}
