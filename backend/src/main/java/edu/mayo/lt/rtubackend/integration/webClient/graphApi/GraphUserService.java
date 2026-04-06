package edu.mayo.lt.rtubackend.integration.webClient.graphApi;

import edu.mayo.lt.rtubackend.security.authenticationHandler.AccessTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class GraphUserService {

    private final GraphUserClient graphUserClient;
    private final AccessTokenService accessTokenService;

    public GraphUserDto findByLanId(Authentication authentication, String lanId) {

        return findSingleByLanId(authentication, lanId).block(Duration.ofSeconds(30));
    }

    private Mono<GraphUserDto> findSingleByLanId(Authentication authentication, String lanId) {

        String accessToken = accessTokenService.getAccessToken(authentication);

        return graphUserClient.findUsersByMailNickname(accessToken, lanId)
                .handle((users, sink) -> {
                    if (users.isEmpty()) {
                        sink.next(null);
                        return;
                    }
                    if (users.size() > 1) {
                        sink.error(new IllegalStateException(
                                "Multiple users found for LAN ID: " + lanId + ". mailNickname may not be unique."
                        ));
                        return;
                    }
                    sink.next(users.get(0));
                });
    }

}
