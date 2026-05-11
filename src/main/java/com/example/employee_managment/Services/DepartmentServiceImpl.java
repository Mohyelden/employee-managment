package com.example.employee_managment.Services;

import com.example.employee_managment.Reposotries.DepartmentRepo;
import com.example.employee_managment.Shared.CustomResponseException;
import com.example.employee_managment.abstracts.DepartmentService;
import com.example.employee_managment.dtos.DepartmentRequestDto;
import com.example.employee_managment.dtos.DepartmentResponseDto;
import com.example.employee_managment.entites.Department;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepo;

    public DepartmentServiceImpl(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public DepartmentResponseDto getDepartmentById(UUID id) {
        Department department = findDepartmentById(id);
        return mapToResponseDto(department);
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto departmentRequestDto) {

        if (departmentRepo.existsByName(departmentRequestDto.name())) {
            throw new CustomResponseException("Department name already exists", HttpStatus.CONFLICT);
        }

        Department department = new Department();
        department.setName(departmentRequestDto.name());

        Department savedDepartment = departmentRepo.save(department);

        return mapToResponseDto(savedDepartment);
    }

    @Override
    public DepartmentResponseDto updateDepartment(UUID id, DepartmentRequestDto departmentRequestDto) {
        Department department = findDepartmentById(id);

        if (departmentRepo.existsByNameAndIdNot(departmentRequestDto.name(), id)) {
            throw new CustomResponseException("Department name already exists", HttpStatus.CONFLICT);
        }

        department.setName(departmentRequestDto.name());

        Department updatedDepartment = departmentRepo.save(department);

        return mapToResponseDto(updatedDepartment);
    }

    @Override
    public void deleteDepartment(UUID id) {
        Department department = findDepartmentById(id);
        departmentRepo.delete(department);
    }

    private Department findDepartmentById(UUID id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "Department not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }

    private DepartmentResponseDto mapToResponseDto(Department department) {
        return new DepartmentResponseDto(
                department.getId(),
                department.getName()
        );
    }
}