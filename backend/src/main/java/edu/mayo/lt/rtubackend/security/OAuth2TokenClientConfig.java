package edu.mayo.lt.rtubackend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2AuthorizationCodeGrantRequest;
import org.springframework.security.oauth2.client.endpoint.RestClientAuthorizationCodeTokenResponseClient;
import org.springframework.security.oauth2.client.http.OAuth2ErrorResponseErrorHandler;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
import org.springframework.security.oauth2.core.http.converter.OAuth2AccessTokenResponseHttpMessageConverter;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;


    /**
     * tokenClient is responsible for exchanging the authorization code for an access token during the OAuth2 login flow.
     *
     * Force Spring Security's OAuth authorization-code token exchange
     * to use JDK HttpClient instead of the default Netty-based path.
     * this is important because the midware container sometimes does not support reactive netty
     */

@Configuration
public class OAuth2TokenClientConfig {

    @Bean
    public OAuth2AccessTokenResponseClient<OAuth2AuthorizationCodeGrantRequest> accessTokenResponseClient() {
        HttpClient jdkHttpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        JdkClientHttpRequestFactory requestFactory = new JdkClientHttpRequestFactory(jdkHttpClient);

        OAuth2AccessTokenResponseHttpMessageConverter tokenResponseMessageConverter =
                new OAuth2AccessTokenResponseHttpMessageConverter();
        tokenResponseMessageConverter.setAccessTokenResponseConverter(
                new NonNullAdditionalParametersTokenResponseConverter()
        );

        @SuppressWarnings("removal")
        RestClient restClient = RestClient.builder()
                .requestFactory(requestFactory)
                .messageConverters(converters -> {
                    converters.clear();
                    converters.add(new FormHttpMessageConverter());
                    converters.add(tokenResponseMessageConverter);
                })
                .defaultStatusHandler(new OAuth2ErrorResponseErrorHandler())
                .build();

        RestClientAuthorizationCodeTokenResponseClient client =
                new RestClientAuthorizationCodeTokenResponseClient();
        client.setRestClient(restClient);

        return client;
    }

    /**
     * this is a customized converter for the access token to pojo
     * */
    static final class NonNullAdditionalParametersTokenResponseConverter
            implements Converter<Map<String, Object>, OAuth2AccessTokenResponse> {

        @Override
        public OAuth2AccessTokenResponse convert(Map<String, Object> source) {
            if (source == null) {
                throw new IllegalArgumentException("Token response body is null");
            }

            String accessToken = requiredString(source, "access_token");

            String tokenTypeValue = stringValue(source.get("token_type"));
            OAuth2AccessToken.TokenType tokenType = OAuth2AccessToken.TokenType.BEARER;
            if (tokenTypeValue != null && !"Bearer".equalsIgnoreCase(tokenTypeValue)) {
                throw new IllegalArgumentException("Unsupported token_type: " + tokenTypeValue);
            }

            long expiresIn = longValue(source.get("expires_in"), 0L);
            Set<String> scopes = parseScopes(source.get("scope"));
            String refreshToken = stringValue(source.get("refresh_token"));

            Map<String, Object> additionalParameters = new LinkedHashMap<>(source);
            additionalParameters.remove("access_token");
            additionalParameters.remove("token_type");
            additionalParameters.remove("expires_in");
            additionalParameters.remove("scope");
            additionalParameters.remove("refresh_token");

            OAuth2AccessTokenResponse.Builder builder = OAuth2AccessTokenResponse
                    .withToken(accessToken)
                    .tokenType(tokenType)
                    .expiresIn(expiresIn)
                    .scopes(scopes)
                    .additionalParameters(additionalParameters);

            if (refreshToken != null && !refreshToken.isBlank()) {
                builder.refreshToken(refreshToken);
            }

            return builder.build();
        }

        private static String requiredString(Map<String, Object> source, String key) {
            String value = stringValue(source.get(key));
            if (value == null || value.isBlank()) {
                throw new IllegalArgumentException("Missing required field: " + key);
            }
            return value;
        }

        private static String stringValue(Object value) {
            return value == null ? null : String.valueOf(value);
        }

        private static long longValue(Object value, long defaultValue) {
            if (value == null) {
                return defaultValue;
            }
            if (value instanceof Number number) {
                return number.longValue();
            }
            return Long.parseLong(String.valueOf(value));
        }

        private static Set<String> parseScopes(Object value) {
            String scope = stringValue(value);
            if (scope == null || scope.isBlank()) {
                return Collections.emptySet();
            }

            Set<String> scopes = new LinkedHashSet<>();
            for (String s : scope.trim().split("\\s+")) {
                if (!s.isBlank()) {
                    scopes.add(s);
                }
            }
            return scopes;
        }
    }
}
