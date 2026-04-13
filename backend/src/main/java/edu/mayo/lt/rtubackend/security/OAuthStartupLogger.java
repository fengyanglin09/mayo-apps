package edu.mayo.lt.rtubackend.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OAuthStartupLogger {

    @Value("${spring.profiles.active:}")
    private String activeProfile;

    @Value("${spring.security.oauth2.client.registration.entra.client-id:}")
    private String clientId;

    @Value("${spring.security.oauth2.client.registration.entra.client-secret:}")
    private String clientSecret;

    @Value("${spring.security.oauth2.client.provider.entra.issuer-uri:}")
    private String issuerUri;

    @EventListener(ApplicationReadyEvent.class)
    public void logConfig() {
        log.info("Active profile: {}", activeProfile);
        log.info("OAuth client-id present? {}", !clientId.isBlank());
        log.info("OAuth issuer-uri: {}", issuerUri);
        log.info("OAuth client-secret present? {}", clientSecret != null && !clientSecret.isBlank());
    }
}
