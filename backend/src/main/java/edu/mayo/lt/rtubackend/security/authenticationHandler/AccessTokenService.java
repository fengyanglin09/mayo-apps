package edu.mayo.lt.rtubackend.security.authenticationHandler;


import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.OAuth2AuthorizeRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccessTokenService {

    private final OAuth2AuthorizedClientManager authorizedClientManager;

    public String getAccessToken(Authentication authentication) {
        if (!(authentication instanceof OAuth2AuthenticationToken oauthToken)) {
            throw new IllegalStateException("Authentication is not OAuth2AuthenticationToken");
        }

        OAuth2AuthorizeRequest authorizeRequest = OAuth2AuthorizeRequest
                .withClientRegistrationId(oauthToken.getAuthorizedClientRegistrationId())
                .principal(oauthToken)
                .build();

        OAuth2AuthorizedClient client = authorizedClientManager.authorize(authorizeRequest);

        if (client == null || client.getAccessToken() == null) {
            throw new IllegalStateException("No OAuth2 access token found for authenticated user");
        }

        return client.getAccessToken().getTokenValue();
    }

    public String extractAttributeFromClaim(Authentication authentication, String attributeName) {
        Object principal = authentication.getPrincipal();

        if (principal instanceof OAuth2User oauth2User) {
            Object value = oauth2User.getAttributes().get(attributeName); // or whatever claim you stored/mapped
            if (value == null) {
                throw new IllegalStateException(attributeName+" not found in OAuth2 principal");
            }
            return value.toString();
        }

//        if (principal instanceof AppSecurityUserDetails userDetails) {
//            return userDetails.getUser().getEmailAddress();
//        }

        throw new IllegalStateException(
                "Unsupported principal type: " + principal.getClass().getName()
        );
    }

}
