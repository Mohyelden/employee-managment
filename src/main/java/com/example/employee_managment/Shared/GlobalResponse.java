package com.example.employee_managment.Shared;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GlobalResponse<T> {

    // هل العملية نجحت أم لا
    private boolean success;

    // رسالة توضيحية
    private String message;

    // البيانات الراجعة من الـ API
    private T data;

    // كود الحالة مثل 200 أو 201
    private int status;

    // نجاح مع بيانات
    public static <T> GlobalResponse<T> success(String message, T data, int status) {
        return new GlobalResponse<>(true, message, data, status);
    }

    // نجاح بدون بيانات
    public static <T> GlobalResponse<T> success(String message, int status) {
        return new GlobalResponse<>(true, message, null, status);
    }
}