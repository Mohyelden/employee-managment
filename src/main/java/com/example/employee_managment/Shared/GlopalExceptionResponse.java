package com.example.employee_managment.Shared;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GlopalExceptionResponse {

    // وقت حدوث الخطأ
    private LocalDateTime timestamp;

    // كود الحالة مثل 400 أو 404
    private int status;

    // اسم الحالة مثل BAD_REQUEST أو NOT_FOUND
    private String error;

    // الرسالة الأساسية للخطأ
    private String message;

    // مسار الـ endpoint الذي حدث فيه الخطأ
    private String path;

    // أخطاء الفاليديشن إن وجدت
    private Map<String, String> validationErrors;
}