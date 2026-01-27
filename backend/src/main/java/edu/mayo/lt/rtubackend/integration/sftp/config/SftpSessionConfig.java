package edu.mayo.lt.rtubackend.integration.sftp.config;

import org.apache.sshd.client.SshClient;
import org.apache.sshd.client.auth.password.UserAuthPasswordFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.sftp.session.DefaultSftpSessionFactory;
import org.springframework.integration.sftp.session.SftpRemoteFileTemplate;

import java.util.List;

@Configuration
public class SftpSessionConfig {

    @Bean
    public DefaultSftpSessionFactory sftpSessionFactory(SftpProps props) {
        DefaultSftpSessionFactory factory = new DefaultSftpSessionFactory(true);

        factory.setHost(props.host());
        factory.setPort(props.port());
        factory.setUser(props.username());
        factory.setPassword(props.password());

        // Host key handling (dev-friendly)
        factory.setAllowUnknownKeys(true);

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
