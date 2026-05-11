package com.example.employee_managment.dtos;

import java.util.UUID;

public record DepartmentResponseDto(
        UUID id,
        String name
) {
}