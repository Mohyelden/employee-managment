package com.example.employee_managment.abstracts;

import com.example.employee_managment.dtos.LeaveRequestRequestDto;
import com.example.employee_managment.dtos.LeaveRequestResponseDto;

import java.util.List;
import java.util.UUID;

public interface LeaveRequestService {

    List<LeaveRequestResponseDto> getAllLeaveRequests();

    LeaveRequestResponseDto getLeaveRequestById(UUID id);

    List<LeaveRequestResponseDto> getLeaveRequestsByEmployeeId(UUID employeeId);

    LeaveRequestResponseDto createLeaveRequest(LeaveRequestRequestDto leaveRequestRequestDto);

    LeaveRequestResponseDto updateLeaveRequest(UUID id, LeaveRequestRequestDto leaveRequestRequestDto);

    void deleteLeaveRequest(UUID id);
}