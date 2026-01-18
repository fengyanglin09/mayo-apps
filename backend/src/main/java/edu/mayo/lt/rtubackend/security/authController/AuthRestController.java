package edu.mayo.lt.rtubackend.security.authController;


import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.dto.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/auth")
public class AuthRestController {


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

        // You stored this in your OAuth2SuccessHandler
        AppSecurityUserDetails userDetails = (AppSecurityUserDetails) auth;

        return ResponseEntity.ok(new UserDto(userDetails.getUser()));
        // returns AppSecurityUser: lanId, firstName, lastName, roles, etc.
    }

}
