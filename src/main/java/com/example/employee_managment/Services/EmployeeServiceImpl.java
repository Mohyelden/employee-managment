package com.example.employee_managment.Services;

import com.example.employee_managment.Reposotries.DepartmentRepo;
import com.example.employee_managment.Reposotries.EmployeeRepo;
import com.example.employee_managment.Shared.CustomResponseException;
import com.example.employee_managment.abstracts.EmployeeService;
import com.example.employee_managment.dtos.EmployeeRequestDto;
import com.example.employee_managment.dtos.EmployeeResponseDto;
import com.example.employee_managment.entites.Department;
import com.example.employee_managment.entites.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final DepartmentRepo departmentRepo;

    public EmployeeServiceImpl(EmployeeRepo employeeRepo, DepartmentRepo departmentRepo) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public EmployeeResponseDto getEmployeeById(UUID id) {
        Employee employee = findEmployeeById(id);
        return mapToResponseDto(employee);
    }

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) {

        if (employeeRepo.existsByEmail(employeeRequestDto.email())) {
            throw new CustomResponseException("Email already exists", HttpStatus.CONFLICT);
        }

        Department department = findDepartmentById(employeeRequestDto.departmentId());

        Employee employee = new Employee();
        employee.setFirstName(employeeRequestDto.firstName());
        employee.setLastName(employeeRequestDto.lastName());
        employee.setEmail(employeeRequestDto.email());
        employee.setPhoneNumber(employeeRequestDto.phoneNumber());
        employee.setHireDate(employeeRequestDto.hireDate());
        employee.setPosition(employeeRequestDto.position());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepo.save(employee);

        return mapToResponseDto(savedEmployee);
    }

    @Override
    public EmployeeResponseDto updateEmployee(UUID id, EmployeeRequestDto employeeRequestDto) {
        Employee employee = findEmployeeById(id);

        if (employeeRepo.existsByEmailAndIdNot(employeeRequestDto.email(), id)) {
            throw new CustomResponseException("Email already exists", HttpStatus.CONFLICT);
        }

        Department department = findDepartmentById(employeeRequestDto.departmentId());

        employee.setFirstName(employeeRequestDto.firstName());
        employee.setLastName(employeeRequestDto.lastName());
        employee.setEmail(employeeRequestDto.email());
        employee.setPhoneNumber(employeeRequestDto.phoneNumber());
        employee.setHireDate(employeeRequestDto.hireDate());
        employee.setPosition(employeeRequestDto.position());
        employee.setDepartment(department);

        Employee updatedEmployee = employeeRepo.save(employee);

        return mapToResponseDto(updatedEmployee);
    }

    @Override
    public void deleteEmployee(UUID id) {
        Employee employee = findEmployeeById(id);
        employeeRepo.delete(employee);
    }

    private Employee findEmployeeById(UUID id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "Employee not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }

    private Department findDepartmentById(UUID id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "Department not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }

    private EmployeeResponseDto mapToResponseDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getHireDate(),
                employee.getPosition(),
                employee.getDepartment().getId(),
                employee.getDepartment().getName()
        );
    }
}