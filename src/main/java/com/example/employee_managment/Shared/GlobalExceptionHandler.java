package com.example.employee_managment.Shared;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // هذا الهاندلر مسؤول عن أخطاء الـ validation
    // مثل firstName فارغ أو email غير صحيح
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GlopalExceptionResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        Map<String, String> errors = new HashMap<>();

        // نجمع كل أخطاء الفاليديشن في شكل field -> message
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        GlopalExceptionResponse response = new GlopalExceptionResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.name(),
                "Validation failed",
                request.getRequestURI(),
                errors
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // هذا الهاندلر مسؤول عن الأخطاء المخصصة التي ننشئها نحن
    @ExceptionHandler(CustomResponseException.class)
    public ResponseEntity<GlopalExceptionResponse> handleCustomException(
            CustomResponseException ex,
            HttpServletRequest request
    ) {
        GlopalExceptionResponse response = new GlopalExceptionResponse(
                LocalDateTime.now(),
                ex.getStatus().value(),
                ex.getStatus().name(),
                ex.getMessage(),
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(ex.getStatus()).body(response);
    }

    // هذا الهاندلر مسؤول عن JSON غير الصحيح
    // مثل إرسال date بصيغة غلط أو UUID بصيغة غلط
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<GlopalExceptionResponse> handleUnreadableMessage(
            HttpMessageNotReadableException ex,
            HttpServletRequest request
    ) {
        GlopalExceptionResponse response = new GlopalExceptionResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.name(),
                "Malformed JSON request or invalid field format",
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // هذا الهاندلر لأي خطأ غير متوقع داخل النظام
    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlopalExceptionResponse> handleGeneralException(
            Exception ex,
            HttpServletRequest request
    ) {
        GlopalExceptionResponse response = new GlopalExceptionResponse(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.name(),
                ex.getMessage(),
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}