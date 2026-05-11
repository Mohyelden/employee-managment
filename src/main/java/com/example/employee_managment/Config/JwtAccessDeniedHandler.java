package com.example.employee_managment.Config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException
    ) throws IOException {

        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json");

        String json = """
                {
                  "timestamp": "%s",
                  "status": 403,
                  "error": "FORBIDDEN",
                  "message": "You do not have permission to access this resource.",
                  "path": "%s",
                  "validationErrors": null
                }
                """.formatted(LocalDateTime.now(), request.getRequestURI());

        response.getWriter().write(json);
    }
}