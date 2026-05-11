package com.example.employee_managment.dtos;

import com.example.employee_managment.entites.LeaveStatus;

import java.time.LocalDate;
import java.util.UUID;

public record LeaveRequestResponseDto(
        UUID id,
        UUID employeeId,
        String employeeName,
        LocalDate startDate,
        LocalDate endDate,
        String reason,
        LeaveStatus status
) {
}