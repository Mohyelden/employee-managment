package com.example.employee_managment.dtos;

import com.example.employee_managment.entites.UserRole;

import java.util.UUID;

public record AuthResponseDto(
        UUID userId,
        String username,
        UserRole role,
        UUID employeeId,
        String employeeName,
        String token
) {
}