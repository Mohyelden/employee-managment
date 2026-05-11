package com.example.employee_managment.Controllers;

import com.example.employee_managment.Shared.GlobalResponse;
import com.example.employee_managment.abstracts.EmployeeService;
import com.example.employee_managment.dtos.EmployeeRequestDto;
import com.example.employee_managment.dtos.EmployeeResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;


    @GetMapping
    public ResponseEntity<GlobalResponse<List<EmployeeResponseDto>>> getAllEmployees() {
        List<EmployeeResponseDto> employees = employeeService.getAllEmployees();

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Employees fetched successfully",
                        employees,
                        HttpStatus.OK.value()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<EmployeeResponseDto>> getEmployeeById(@PathVariable UUID id) {
        EmployeeResponseDto employee = employeeService.getEmployeeById(id);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Employee fetched successfully",
                        employee,
                        HttpStatus.OK.value()
                )
        );
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<EmployeeResponseDto>> createEmployee(
            @Valid @RequestBody EmployeeRequestDto employeeRequestDto
    ) {
        EmployeeResponseDto createdEmployee = employeeService.createEmployee(employeeRequestDto);

        return ResponseEntity
                .created(URI.create("/employee/" + createdEmployee.id()))
                .body(
                        GlobalResponse.success(
                                "Employee created successfully",
                                createdEmployee,
                                HttpStatus.CREATED.value()
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalResponse<EmployeeResponseDto>> updateEmployee(
            @PathVariable UUID id,
            @Valid @RequestBody EmployeeRequestDto employeeRequestDto
    ) {
        EmployeeResponseDto employee = employeeService.updateEmployee(id, employeeRequestDto);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Employee updated successfully",
                        employee,
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}