package com.example.employee_managment.dtos;

import jakarta.validation.constraints.NotBlank;

public record DepartmentRequestDto(

        @NotBlank(message = "Department name is required")
        String name

) {
}