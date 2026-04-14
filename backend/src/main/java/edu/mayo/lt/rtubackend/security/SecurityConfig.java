package edu.mayo.lt.rtubackend.security;


import edu.mayo.lt.rtubackend.security.authenticationHandler.OAuth2LoginSuccessHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequest;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@Slf4j
public class SecurityConfig {

    private final OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler;


    @Bean
    @Order(1)
    SecurityFilterChain api(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/external/**")
                .cors(withDefaults())
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // allow preflight
                        .anyRequest().authenticated()
                )
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(withDefaults()));

        return http.build();
    }

    @Bean
    @Order(2)
    public SecurityFilterChain web(
            HttpSecurity http,
            OAuth2AccessTokenResponseClient<OAuth2AuthorizationCodeGrantRequest> accessTokenResponseClient

    ) throws Exception {

//        http.securityMatcher(); // to limit security filter to specific request patterns if needed

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                              "/favicon.ico",
                                "/index.html",
                                // Angular build outputs
                                "/*.js", "/*.css", "/*.woff2", "/*.woff", "/*.ttf", "/*.png", "/*.svg",
                                // Optional for assets folder
                                "/assets/**", "/static/**"
                        ).permitAll()
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/swagger-ui.html"
                        ).permitAll()
                        .requestMatchers(
                                "/appAuthenticate",
                                "/appLogin",
                                "/appError",
                                "/appAccessdenied"
                        ).permitAll()

                        .anyRequest()
                        .fullyAuthenticated()
                        //.hasAnyRole("EDITOR", "ADMIN", "USER") // restrict all other endpoints to authenticated users with specific roles
                )
                .oauth2Login(oauth -> oauth
                        .loginPage("/appAuthenticate")//this prevents default login page showing up
                        .successHandler(oAuth2LoginSuccessHandler)
                        .failureHandler((request, response, exception) -> {
//                            exception.printStackTrace();
                            log.error("OAuth login failed", exception);
                            response.sendRedirect("/appError");
                        })
                        .tokenEndpoint(token -> token
                                .accessTokenResponseClient(accessTokenResponseClient)
                        )
                )
                .formLogin(AbstractHttpConfigurer::disable) // Disable form login
                .logout(logout -> logout
                        .logoutSuccessUrl("/") //specifies where the user is redirected after a successful logout (e.g., /).
                        .logoutUrl("/appLogout") //defines the endpoint that triggers the logout process (e.g., /appLogout). When a user accesses this URL, Spring Security logs them out.
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                )
                .exceptionHandling(exception -> exception.accessDeniedPage("/appAccessdenied"))
                .sessionManagement(session -> session
                        .maximumSessions(1)
                        .maxSessionsPreventsLogin(false) // allows new login, invalidates old session, otherwise, user cannot login again if max is reached
                        .expiredUrl("/appLogin?session-expired") // redirect to Angular route instead of sending 401
                )
                // Disable CSRF since Angular handles it client-side
                .csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }
}
