package com.example.employee_managment.Controllers;

import com.example.employee_managment.Shared.GlobalResponse;
import com.example.employee_managment.abstracts.LeaveRequestService;
import com.example.employee_managment.dtos.LeaveRequestRequestDto;
import com.example.employee_managment.dtos.LeaveRequestResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<LeaveRequestResponseDto>>> getAllLeaveRequests() {
        List<LeaveRequestResponseDto> leaveRequests = leaveRequestService.getAllLeaveRequests();

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Leave requests fetched successfully",
                        leaveRequests,
                        HttpStatus.OK.value()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<LeaveRequestResponseDto>> getLeaveRequestById(
            @PathVariable UUID id
    ) {
        LeaveRequestResponseDto leaveRequest = leaveRequestService.getLeaveRequestById(id);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Leave request fetched successfully",
                        leaveRequest,
                        HttpStatus.OK.value()
                )
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<GlobalResponse<List<LeaveRequestResponseDto>>> getLeaveRequestsByEmployeeId(
            @PathVariable UUID employeeId
    ) {
        List<LeaveRequestResponseDto> leaveRequests =
                leaveRequestService.getLeaveRequestsByEmployeeId(employeeId);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Employee leave requests fetched successfully",
                        leaveRequests,
                        HttpStatus.OK.value()
                )
        );
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<LeaveRequestResponseDto>> createLeaveRequest(
            @Valid @RequestBody LeaveRequestRequestDto leaveRequestRequestDto
    ) {
        LeaveRequestResponseDto createdLeaveRequest =
                leaveRequestService.createLeaveRequest(leaveRequestRequestDto);

        return ResponseEntity
                .created(URI.create("/leave-requests/" + createdLeaveRequest.id()))
                .body(
                        GlobalResponse.success(
                                "Leave request created successfully",
                                createdLeaveRequest,
                                HttpStatus.CREATED.value()
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalResponse<LeaveRequestResponseDto>> updateLeaveRequest(
            @PathVariable UUID id,
            @Valid @RequestBody LeaveRequestRequestDto leaveRequestRequestDto
    ) {
        LeaveRequestResponseDto updatedLeaveRequest =
                leaveRequestService.updateLeaveRequest(id, leaveRequestRequestDto);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Leave request updated successfully",
                        updatedLeaveRequest,
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaveRequest(@PathVariable UUID id) {
        leaveRequestService.deleteLeaveRequest(id);
        return ResponseEntity.noContent().build();
    }
}