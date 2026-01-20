package com.gipit.bookshop_backend.components.Oauth2Client;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
public  class OAuth2LoginFailureHandler implements AuthenticationFailureHandler {

    @Value(("${fontend.url:http://localhost:3000}"))
    private String fontendUrl;
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        String errorMessage= URLEncoder.encode("Login fail"+exception.getMessage(), StandardCharsets.UTF_8);
        String redirect= fontendUrl+"/login?error="+errorMessage;
        response.sendRedirect(redirect);
    }
}
