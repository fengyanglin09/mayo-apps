package edu.mayo.lt.rtubackend.security.authenticationHandler;

import edu.mayo.it.security.appSecurityUser.AppSecurityDefaultUser;
import edu.mayo.it.security.appSecurityUser.AzureGraphApiUser;
import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserRole;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final OAuth2AuthorizedClientService authorizedClientService;
    private final GraphService graphService;
    private final UserRepository userRepository;
//    private final JwtDecoder jwtDecoder;

//    private final SavedRequestAwareAuthenticationSuccessHandler defaultHandler = new SavedRequestAwareAuthenticationSuccessHandler();

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        OAuth2AuthenticationToken oauthToken = (OAuth2AuthenticationToken)authentication;
        OAuth2AuthorizedClient client = authorizedClientService.loadAuthorizedClient(
                oauthToken.getAuthorizedClientRegistrationId(),
                oauthToken.getName());

        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();
        @SuppressWarnings("unchecked")
        List<String> roles = (List<String>) oauth2User.getAttributes().get("roles");

        String accessToken = client.getAccessToken().getTokenValue();

        //update or save user info in the database
        UserEntity userEntity = saveOrUpdateUser(accessToken, roles);

        //Update the authentication principal with our custom user details and update the spring security context
//        updateAuthenticatedPrincipal(roles, userEntity, client);

        //redirect back to Angular app
        response.sendRedirect("/");

    }

    private void updateAuthenticatedPrincipal(List<String> roles, UserEntity userEntity, OAuth2AuthorizedClient client) {
        //Update the authentication principal
        Collection<? extends GrantedAuthority> authorities = Objects.nonNull(roles)? roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase())).toList()
                : List.of();

        AppSecurityDefaultUser appSecurityUser = AppSecurityDefaultUser.builder()
                .lanId(userEntity.getLanId())
                .firstName(userEntity.getFirstname())
                .lastName(userEntity.getLastname())
                .fullName(userEntity.getFullname())
                .emailAddress(userEntity.getEmailAddress())
                .department(userEntity.getDepartment())
                .jobTitle(userEntity.getJobTitle())
                .roles(roles)
                .photo(userEntity.getPhoto()) // set photo if needed
                .build();


        AppSecurityUserDetails userDetails = new AppSecurityUserDetails(appSecurityUser, authorities);

        userDetails.setAuthenticated(true);

        userDetails.setAccessToken(client.getAccessToken().getTokenValue());

        // Replace the authentication in the security context
        SecurityContextHolder.getContext().setAuthentication(userDetails);
    }

    private UserEntity saveOrUpdateUser(String accessToken, List<String> roles) {
        // Fetch detailed Graph info
        AzureGraphApiUser graphUser = graphService.getGraphUser(accessToken);
        byte[] photo = graphService.getUserPhoto(accessToken);

        // Persist or update

        UserEntity user = userRepository.findByEmailAddress(graphUser.getEmailAddress())
                .orElseGet(()->new UserEntity(graphUser));

        Set<UserRole> userRoles = Objects.nonNull(roles)? roles.stream()
                .map(UserRole::valueOf) // or use a custom mapping if needed
                .collect(Collectors.toSet()) : Set.of();

        user.setRoles(userRoles)
                .setPhoto(photo)
                .setDepartment(graphUser.getDepartment())
                .setJobTitle(graphUser.getJobTitle())
                .setEmailAddress(graphUser.getEmailAddress())
                .setFirstname(graphUser.getFirstName())
                .setLastname(graphUser.getLastName())
                .setFullname(graphUser.getFullName());

        if (photo != null) {
            user.setPhoto(photo);
        }

        user.setAccessDateTime(Instant.now());

        return userRepository.save(user);
    }
}
