package edu.mayo.lt.rtubackend.integration.mail;

import edu.mayo.lt.rtubackend.config.appProp.AppInfoProps;
import edu.mayo.lt.rtubackend.config.appProp.AppMailProps;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailSenderService {
    private final JavaMailSender mailSender;
    private final AppInfoProps  appInfo;
    private final AppMailProps  mailProps;
    private final Environment environment;

    public void sendExceptionAlertEmail(String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(mailProps.from());
            message.setTo(mailProps.alertTo());
            message.setSubject(String.format("ENV:{%s} - %s", appInfo.appEnvironment(), subject));
            message.setText(body);

            mailSender.send(message);
        } catch (MailException ex) {
            // Never let email failure hide the original app error
            log.error("Failed to send exception alert email", ex);
        }
    }

}
