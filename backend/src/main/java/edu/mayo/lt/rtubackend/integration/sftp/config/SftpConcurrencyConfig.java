package edu.mayo.lt.rtubackend.integration.sftp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.ExecutorChannel;
import org.springframework.messaging.MessageChannel;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class SftpConcurrencyConfig {

    @Bean
    public ThreadPoolTaskExecutor sftpProcessingExecutor(SftpProps props) {
        ThreadPoolTaskExecutor exec = new ThreadPoolTaskExecutor();
        exec.setCorePoolSize(props.concurrency().corePoolSize());
        exec.setMaxPoolSize(props.concurrency().maxPoolSize());
        exec.setQueueCapacity(props.concurrency().queueCapacity());
        exec.setThreadNamePrefix("sftp-proc-");
        exec.initialize();
        return exec;
    }

    @Bean
    public MessageChannel sftpProcessingChannel(ThreadPoolTaskExecutor sftpProcessingExecutor) {
        // Messages sent to this channel are executed by the pool -> concurrent .handle() work
        return new ExecutorChannel(sftpProcessingExecutor);
    }
}
