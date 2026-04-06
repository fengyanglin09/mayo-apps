package edu.mayo.lt.rtubackend.config;

import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import edu.mayo.lt.rtubackend.security.authenticationHandler.AccessTokenService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
@RequiredArgsConstructor
public class UserArgumentResolver implements HandlerMethodArgumentResolver {

    private final UserRepository userRepository;
    private final AccessTokenService accessTokenService;

    @Override
    public boolean supportsParameter(MethodParameter methodParameter) {
        return UserEntity.class.isAssignableFrom(methodParameter.getParameterType());
    }


    @Override
    public Object resolveArgument(@NotNull MethodParameter methodParameter,
                                  ModelAndViewContainer modelAndViewContainer,
                                  @NotNull NativeWebRequest nativeWebRequest,
                                  WebDataBinderFactory webDataBinderFactory) {
        if (supportsParameter(methodParameter)) {

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (authentication == null) {
                throw new IllegalStateException("No authentication found");
            }

            String emailAddress = accessTokenService.extractAttributeFromClaim(authentication, "email");

            return this.userRepository.findByEmailAddress(emailAddress).orElseThrow(()->
                    new IllegalStateException("No user found for emailAddress: " + emailAddress));
        }
        throw new IllegalStateException("Resolve argument called on unsupported parameter.");
    }

//    private String extractEmailAddress(Authentication authentication) {
//        Object principal = authentication.getPrincipal();
//
//        if (principal instanceof OAuth2User oauth2User) {
//            Object value = oauth2User.getAttributes().get("email"); // or whatever claim you stored/mapped
//            if (value == null) {
//                throw new IllegalStateException("email not found in OAuth2 principal");
//            }
//            return value.toString();
//        }
//
//        if (principal instanceof AppSecurityUserDetails userDetails) {
//            return userDetails.getUser().getEmailAddress();
//        }
//
//        throw new IllegalStateException(
//                "Unsupported principal type: " + principal.getClass().getName()
//        );
//    }

}
