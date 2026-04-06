package edu.mayo.lt.rtubackend.security.authController;


import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.dto.UserDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import edu.mayo.lt.rtubackend.security.authenticationHandler.AccessTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private final AccessTokenService accessTokenService;
    private final UserRepository userRepository;

    /**
     * this is used to test if the user is authenticated
     * */
    @GetMapping("/authentication-status")
    public ResponseEntity<?> authStatus() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth.getAuthorities().isEmpty()) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/me")
    public ResponseEntity<?> getAuthenticatedUser() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()
                || auth.getPrincipal().equals("anonymousUser")) {
            return ResponseEntity.status(401).build();
        }


        String emailAddress = this.accessTokenService.extractAttributeFromClaim(auth, "email");

        UserEntity userEntity = this.userRepository.findByEmailAddress(emailAddress).orElseThrow(() ->
                new IllegalStateException("No user found for emailAddress: " + emailAddress));

        return ResponseEntity.ok(UserDto.fromEntity(userEntity));
    }

}
