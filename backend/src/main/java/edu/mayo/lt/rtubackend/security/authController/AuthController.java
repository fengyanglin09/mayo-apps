package edu.mayo.lt.rtubackend.security.authController;


import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

@Controller
public class AuthController {

    @GetMapping("/appAuthenticate")
    public void login(HttpServletResponse response) throws IOException {
        response.sendRedirect("/oauth2/authorization/entra");
    }

}
