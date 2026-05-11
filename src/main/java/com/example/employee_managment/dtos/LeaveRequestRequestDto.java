package com.example.employee_managment.dtos;

import com.example.employee_managment.entites.LeaveStatus;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record LeaveRequestRequestDto(

        @NotNull(message = "Employee ID is required")
        UUID employeeId,

        @NotNull(message = "Start date is required")
        LocalDate startDate,

        @NotNull(message = "End date is required")
        LocalDate endDate,

        String reason,

        @NotNull(message = "Status is required")
        LeaveStatus status
) {
}