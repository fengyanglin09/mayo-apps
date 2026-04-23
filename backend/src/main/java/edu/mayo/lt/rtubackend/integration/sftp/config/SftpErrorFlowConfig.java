package edu.mayo.lt.rtubackend.integration.sftp.config;


import edu.mayo.lt.rtubackend.config.appProp.AppInfoProps;
import edu.mayo.lt.rtubackend.config.appProp.AppMailProps;
import edu.mayo.lt.rtubackend.integration.mail.EmailSenderService;
import edu.mayo.lt.rtubackend.integration.mail.template.EmailTemplateService;
import edu.mayo.lt.rtubackend.integration.mail.template.ExceptionAlertContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.support.ErrorMessage;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class SftpErrorFlowConfig {

    private final EmailSenderService emailSenderService;
    private final EmailTemplateService emailTemplateService;
    private final AppInfoProps appInfo;

    @Bean
    public IntegrationFlow sftpErrorFlow(@Qualifier("sftpErrorChannel") MessageChannel sftpErrorChannel) {

        return IntegrationFlow
                .from(sftpErrorChannel)
                .handle(Message.class, (message, headers) -> {

                    String traceId = UUID.randomUUID().toString();
                    MDC.put("traceId", traceId);

                    Throwable ex = extractThrowable(message);

                    ExceptionAlertContext context = new ExceptionAlertContext(
                            appInfo.appName(),
                            appInfo.appEnvironment(),
                            "SFTP Integration",
                            "HIGH",
                            "RTU Form Processing Failure",
                            "An exception occurred while processing an inbound file.",
                            MDC.get("traceId"),
                            System.getenv("K_REVISION"),
                            Instant.now(),
                            ex,
                            Map.of(
                                    "table", "phase",
                                    "operation", "insert"
                            )
                    );

                    String subject = this.emailTemplateService.buildSubject(context);

                    String body = this.emailTemplateService.buildExceptionHtmlBody(context);



                    try {
                        emailSenderService.sendExceptionAlertEmail(subject, body);
                    } catch (Exception emailEx) {
                        log.error("Failed to send SFTP failure email", emailEx);
                    }
                    finally {
                        MDC.remove("traceId");
                    }

                    return null;
                }).get();

    }

    private Throwable extractThrowable(Message<?> message) {
        Object payload = message.getPayload();

        if (payload instanceof ErrorMessage em && em.getPayload() != null) {
            return em.getPayload();
        }

        if (payload instanceof Throwable t) {
            return t;
        }

        return new RuntimeException("Unknown error payload: " + payload);
    }

}
