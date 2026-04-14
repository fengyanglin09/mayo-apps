package edu.mayo.lt.rtubackend.integration.mail;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.OffsetDateTime;

@Service
public class EmailComposeService {


    public String buildEmailBody(Exception ex, HttpServletRequest request) {
        StringWriter sw = new StringWriter();
        ex.printStackTrace(new PrintWriter(sw));

        return """
                Exception alert

                Time: %s
                Request URI: %s
                Method: %s
                Exception: %s
                Message: %s

                Stack trace:
                %s
                """.formatted(
                OffsetDateTime.now(),
                request.getRequestURI(),
                request.getMethod(),
                ex.getClass().getName(),
                ex.getMessage(),
                sw
        );
    }


}
