package edu.mayo.lt.rtubackend.integration.webClient;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.JdkClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;

import java.net.http.HttpClient;
import java.time.Duration;

@Configuration
public class WebClientConfig {

    /**
     *     // Provide an explicit WebClient.Builder bean so IDEs and static analysis
     *     // can see a builder bean for autowiring (Spring Boot also auto-configures
     *     // one at runtime). This is harmless and lets you customize the builder
     *     // globally if needed.
     *
     *     note: this setup is used when reactive netty is not supported by the container
     *
     * */

    @Bean
    public WebClient.Builder webClientBuilder() {
        HttpClient jdkHttpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        return WebClient.builder()
                .clientConnector(new JdkClientHttpConnector(jdkHttpClient));
    }

}
