package edu.mayo.lt.rtubackend.integration.webClient.graphApi;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration("microsoftGraphWebClientConfig")
public class GraphClientConfig {

    @Bean(name = "microsoftGraphApiWebClient")
    public WebClient graphWebClient(
            WebClient.Builder builder,
            @Value("${graph.base-url:https://graph.microsoft.com/v1.0}") String graphBaseUrl
    ) {
        return builder
                .baseUrl(graphBaseUrl)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }



}
