package edu.mayo.lt.rtubackend.integration.mail;

import edu.mayo.lt.rtubackend.config.appProp.AppInfoProps;
import edu.mayo.lt.rtubackend.config.appProp.AppMailProps;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailSenderService {
    private final JavaMailSender mailSender;
    private final AppInfoProps  appInfo;
    private final AppMailProps  mailProps;
    private final Environment environment;

    @Async
    public void sendExceptionAlertEmail(String subject, String htmlBody) {
        try {
            String[] recipients = parseRecipients(mailProps.alertTo());
            if (recipients.length == 0) {
                log.warn("No alert recipients configured (mailProps.alertTo() is empty). Skipping alert email.");
                return;
            }

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setFrom(mailProps.from());
            helper.setTo(recipients);
            helper.setSubject(subject);

            // true = treat body as HTML
            helper.setText(htmlBody, true);

            log.info("Sending exception alert email to {} with subject={}", Arrays.toString(recipients), subject);
            mailSender.send(message);
        } catch (Exception ex) {
            // Never let email failure hide the original app error
            log.error("Failed to send exception alert email", ex);
        }
    }

    @Async
    public void sendPlainTextExceptionAlertEmail(String subject, String body) {
        try {
            String[] recipients = parseRecipients(mailProps.alertTo());
            if (recipients.length == 0) {
                log.warn("No alert recipients configured (mailProps.alertTo() is empty). Skipping alert email.");
                return;
            }

            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(mailProps.from());
            message.setTo(recipients);
            message.setSubject(subject);
            message.setText(body);

            log.info("Sending plain-text exception alert email to {} with subject={}", Arrays.toString(recipients), subject);
            mailSender.send(message);
        } catch (MailException ex) {
            // Never let email failure hide the original app error
            log.error("Failed to send exception alert email", ex);
        }
    }

    /**
     * Helper to parse a recipient string into an array. Accepts comma or semicolon separated lists.
     * If input is already empty/null returns an empty array.
     */
    private String[] parseRecipients(String recipients) {
        if (recipients == null) return new String[0];
        return Arrays.stream(recipients.split("[,;]"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);
    }

}
