package com.example.employee_managment.Config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {

        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json");

        String json = """
                {
                  "timestamp": "%s",
                  "status": 401,
                  "error": "UNAUTHORIZED",
                  "message": "You must login first. Missing or invalid token.",
                  "path": "%s",
                  "validationErrors": null
                }
                """.formatted(LocalDateTime.now(), request.getRequestURI());

        response.getWriter().write(json);
    }
}