package edu.mayo.lt.rtubackend.config;

import edu.mayo.it.security.appSecurityUser.AppSecurityUser;
import edu.mayo.it.security.appSecurityUserDetails.AppSecurityUserDetails;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.repository.UserRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
@RequiredArgsConstructor
public class UserArgumentResolver implements HandlerMethodArgumentResolver {

    private final UserRepository userRepository;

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

            AppSecurityUser appSecurityUser = ((AppSecurityUserDetails) SecurityContextHolder.getContext().getAuthentication()).getUser();

            return this.userRepository.findByLanId(appSecurityUser.getLanId()).orElseThrow(()->
                    new IllegalStateException("No user found for lanId: " + appSecurityUser.getLanId()));
        }
        throw new IllegalStateException("Resolve argument called on unsupported parameter.");
    }

}
