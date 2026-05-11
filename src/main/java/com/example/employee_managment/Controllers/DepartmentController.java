package com.example.employee_managment.Controllers;

import com.example.employee_managment.Shared.GlobalResponse;
import com.example.employee_managment.abstracts.DepartmentService;
import com.example.employee_managment.dtos.DepartmentRequestDto;
import com.example.employee_managment.dtos.DepartmentResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<DepartmentResponseDto>>> getAllDepartments() {
        List<DepartmentResponseDto> departments = departmentService.getAllDepartments();

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Departments fetched successfully",
                        departments,
                        HttpStatus.OK.value()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<DepartmentResponseDto>> getDepartmentById(@PathVariable UUID id) {
        DepartmentResponseDto department = departmentService.getDepartmentById(id);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Department fetched successfully",
                        department,
                        HttpStatus.OK.value()
                )
        );
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<DepartmentResponseDto>> createDepartment(
            @Valid @RequestBody DepartmentRequestDto departmentRequestDto
    ) {
        DepartmentResponseDto createdDepartment = departmentService.createDepartment(departmentRequestDto);

        return ResponseEntity
                .created(URI.create("/department/" + createdDepartment.id()))
                .body(
                        GlobalResponse.success(
                                "Department created successfully",
                                createdDepartment,
                                HttpStatus.CREATED.value()
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalResponse<DepartmentResponseDto>> updateDepartment(
            @PathVariable UUID id,
            @Valid @RequestBody DepartmentRequestDto departmentRequestDto
    ) {
        DepartmentResponseDto department = departmentService.updateDepartment(id, departmentRequestDto);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Department updated successfully",
                        department,
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable UUID id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}