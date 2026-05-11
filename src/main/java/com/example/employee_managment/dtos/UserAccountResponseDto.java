package com.example.employee_managment.dtos;

import com.example.employee_managment.entites.UserRole;

import java.util.UUID;

public record UserAccountResponseDto(
        UUID id,
        String username,
        UserRole role,
        UUID employeeId,
        String employeeName
) {
}