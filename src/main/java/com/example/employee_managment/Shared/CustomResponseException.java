package com.example.employee_managment.Shared;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CustomResponseException extends RuntimeException {

    // نخزن HttpStatus لكي نتحكم في status code بسهولة
    private final HttpStatus status;

    public CustomResponseException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}