package edu.mayo.lt.rtubackend.integration.webClient.graphApi;


import edu.mayo.lt.rtubackend.exception.GraphClientException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class GraphUserClient {

    private static final String[] USER_FIELDS = new String[]{
            "city",
            "department",
            "displayName",
            "employeeId",
            "givenName",
            "id",
            "jobTitle",
            "mail",
            "mailNickname",
            "officeLocation",
            "onPremisesSecurityIdentifier",
            "state",
            "surname",
            "businessPhones",
            "mobilePhone"
    };


    private final WebClient graphWebClient;


    public GraphUserClient(@Qualifier("microsoftGraphApiWebClient") WebClient graphWebClient) {
        this.graphWebClient = graphWebClient;
    }

    public Mono<List<GraphUserDto>> findUsersByMailNickname(String graphAccessToken, String mailNickname) {
        MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<>();
        queryParams.add("$filter", "mailNickname eq '" + escapeODataString(mailNickname) + "'");
        queryParams.add("$select", String.join(",", USER_FIELDS));

        return graphWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/users")
                        .queryParams(queryParams)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + graphAccessToken)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(String.class)
                                .defaultIfEmpty("")
                                .flatMap(body -> Mono.error(new GraphClientException(
                                        "Graph call failed with status %s. Body: %s"
                                                .formatted(response.statusCode(), body)
                                )))
                )
                .bodyToMono(new ParameterizedTypeReference<GraphListResponse<GraphUserDto>>() {})
                .map(GraphListResponse::value)
                .map(list -> list == null ? List.of() : list);
    }


    public Mono<List<GraphUserDto>> findUsersByMailNicknamePrefix(String graphAccessToken, String prefix) {
        MultiValueMap<String, String> queryParams = new LinkedMultiValueMap<>();
        queryParams.add("$filter", "startsWith(mailNickname,'" + escapeODataString(prefix) + "')");
        queryParams.add("$select", String.join(",", USER_FIELDS));

        return graphWebClient
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/users")
                        .queryParams(queryParams)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + graphAccessToken)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(String.class)
                                .defaultIfEmpty("")
                                .flatMap(body -> Mono.error(new GraphClientException(
                                        "Graph call failed with status %s. Body: %s"
                                                .formatted(response.statusCode(), body)
                                )))
                )
                .bodyToMono(new ParameterizedTypeReference<GraphListResponse<GraphUserDto>>() {})
                .map(GraphListResponse::value)
                .map(list -> list == null ? List.of() : list);
    }

    private String escapeODataString(String value) {
        return value == null ? "" : value.replace("'", "''");
    }

}
