package com.example.employee_managment.abstracts;

import com.example.employee_managment.dtos.DepartmentRequestDto;
import com.example.employee_managment.dtos.DepartmentResponseDto;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    List<DepartmentResponseDto> getAllDepartments();

    DepartmentResponseDto getDepartmentById(UUID id);

    DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto);

    DepartmentResponseDto updateDepartment(UUID id, DepartmentRequestDto departmentRequestDto);

    void deleteDepartment(UUID id);
}