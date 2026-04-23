package edu.mayo.lt.rtubackend.integration.sftp.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.sshd.client.auth.password.UserAuthPasswordFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.integration.sftp.session.DefaultSftpSessionFactory;
import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;

import java.util.List;

@Configuration
@Slf4j
public class SftpSessionConfig {

//    private static final Logger logger = LoggerFactory.getLogger(SftpSessionConfig.class);

    @Bean
    public DefaultSftpSessionFactory sftpSessionFactory(SftpProps props) {
        DefaultSftpSessionFactory factory = new DefaultSftpSessionFactory(true);

        factory.setHost(props.host());
        factory.setPort(props.port());
        factory.setUser(props.username());
        factory.setPassword(props.password());

        // Host key handling (dev-friendly)
        // By default we prefer to use a known_hosts file shipped on the classpath.
        factory.setAllowUnknownKeys(false);
        // Load known_hosts from classpath (do NOT pass a literal "classpath:" string to FileSystemResource)
        Resource knownHosts = new ClassPathResource("trusted-host/known_hosts");
        if (knownHosts.exists()) {
            factory.setKnownHostsResource(knownHosts);
        } else {
            // In development environments it's convenient to fall back to allowing unknown keys
            // rather than failing with FileNotFoundException. In production you should ensure
            // the known_hosts file is present and remove this fallback.
            System.out.println("cannot find known hosts file");
            log.warn("Known hosts resource not found on classpath: trusted-host/known_hosts. Falling back to allowUnknownKeys=true.");
            factory.setAllowUnknownKeys(true);
        }

        // IMPORTANT: logs show the client tries keyboard-interactive and can't answer prompts.
        // Force password-only auth so it won't attempt keyboard-interactive.
        factory.setSshClientConfigurer(sshClient ->
                sshClient.setUserAuthFactories(List.of(new UserAuthPasswordFactory()))
        ); // available in SI 7.x :contentReference[oaicite:1]{index=1}

        // Optional: increase from default 30s (your earlier timeouts were 30000ms)
        factory.setTimeout(60_000); // also in SI 7.x :contentReference[oaicite:2]{index=2}

        return factory;
    }

    @Bean
    public SftpRemoteFileTemplate sftpTemplate(DefaultSftpSessionFactory sf) {
        return new SftpRemoteFileTemplate(sf);
    }
}
