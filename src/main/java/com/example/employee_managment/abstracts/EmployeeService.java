package com.example.employee_managment.abstracts;

import com.example.employee_managment.dtos.EmployeeRequestDto;
import com.example.employee_managment.dtos.EmployeeResponseDto;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {

    List<EmployeeResponseDto> getAllEmployees();

    EmployeeResponseDto getEmployeeById(UUID id);

    EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);

    EmployeeResponseDto updateEmployee(UUID id, EmployeeRequestDto employeeRequestDto);

    void deleteEmployee(UUID id);
}