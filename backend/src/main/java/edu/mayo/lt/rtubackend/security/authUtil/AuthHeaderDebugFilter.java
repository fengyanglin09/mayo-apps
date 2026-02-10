package edu.mayo.lt.rtubackend.security.authUtil;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
@Profile("DEV")
public class AuthHeaderDebugFilter implements Filter {
    private static final Logger log = LoggerFactory.getLogger(AuthHeaderDebugFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        String auth = req.getHeader("Authorization");

        log.info("Authorization header present? {} valuePrefix={}",
                auth != null,
                auth == null ? "null" : auth.substring(0, Math.min(auth.length(), 15)));

        chain.doFilter(request, response);
    }
}
