package edu.mayo.lt.rtubackend.integration.webClient;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    // Provide an explicit WebClient.Builder bean so IDEs and static analysis
    // can see a builder bean for autowiring (Spring Boot also auto-configures
    // one at runtime). This is harmless and lets you customize the builder
    // globally if needed.
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

}
