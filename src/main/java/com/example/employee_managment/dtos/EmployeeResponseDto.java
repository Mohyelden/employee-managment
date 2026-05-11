package com.example.employee_managment.dtos;

import java.time.LocalDate;
import java.util.UUID;

public record EmployeeResponseDto(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate hireDate,
        String position,
        UUID departmentId,
        String departmentName
) {
}