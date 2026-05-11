package com.example.employee_managment.Services;

import com.example.employee_managment.Reposotries.EmployeeRepo;
import com.example.employee_managment.Reposotries.LeaveRequestRepo;
import com.example.employee_managment.Shared.CustomResponseException;
import com.example.employee_managment.abstracts.LeaveRequestService;
import com.example.employee_managment.dtos.LeaveRequestRequestDto;
import com.example.employee_managment.dtos.LeaveRequestResponseDto;
import com.example.employee_managment.entites.Employee;
import com.example.employee_managment.entites.LeaveRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class LeaveRequestServiceImpl implements LeaveRequestService {

    private final LeaveRequestRepo leaveRequestRepo;
    private final EmployeeRepo employeeRepo;

    public LeaveRequestServiceImpl(LeaveRequestRepo leaveRequestRepo, EmployeeRepo employeeRepo) {
        this.leaveRequestRepo = leaveRequestRepo;
        this.employeeRepo = employeeRepo;
    }

    @Override
    public List<LeaveRequestResponseDto> getAllLeaveRequests() {
        return leaveRequestRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public LeaveRequestResponseDto getLeaveRequestById(UUID id) {
        LeaveRequest leaveRequest = findLeaveRequestById(id);
        return mapToResponseDto(leaveRequest);
    }

    @Override
    public List<LeaveRequestResponseDto> getLeaveRequestsByEmployeeId(UUID employeeId) {
        findEmployeeById(employeeId);

        return leaveRequestRepo.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public LeaveRequestResponseDto createLeaveRequest(LeaveRequestRequestDto leaveRequestRequestDto) {

        validateDates(
                leaveRequestRequestDto.startDate(),
                leaveRequestRequestDto.endDate()
        );

        Employee employee = findEmployeeById(leaveRequestRequestDto.employeeId());

        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setStartDate(leaveRequestRequestDto.startDate());
        leaveRequest.setEndDate(leaveRequestRequestDto.endDate());
        leaveRequest.setReason(leaveRequestRequestDto.reason());
        leaveRequest.setStatus(leaveRequestRequestDto.status());

        LeaveRequest savedLeaveRequest = leaveRequestRepo.save(leaveRequest);

        return mapToResponseDto(savedLeaveRequest);
    }

    @Override
    public LeaveRequestResponseDto updateLeaveRequest(UUID id, LeaveRequestRequestDto leaveRequestRequestDto) {

        validateDates(
                leaveRequestRequestDto.startDate(),
                leaveRequestRequestDto.endDate()
        );

        LeaveRequest leaveRequest = findLeaveRequestById(id);
        Employee employee = findEmployeeById(leaveRequestRequestDto.employeeId());

        leaveRequest.setEmployee(employee);
        leaveRequest.setStartDate(leaveRequestRequestDto.startDate());
        leaveRequest.setEndDate(leaveRequestRequestDto.endDate());
        leaveRequest.setReason(leaveRequestRequestDto.reason());
        leaveRequest.setStatus(leaveRequestRequestDto.status());

        LeaveRequest updatedLeaveRequest = leaveRequestRepo.save(leaveRequest);

        return mapToResponseDto(updatedLeaveRequest);
    }

    @Override
    public void deleteLeaveRequest(UUID id) {
        LeaveRequest leaveRequest = findLeaveRequestById(id);
        leaveRequestRepo.delete(leaveRequest);
    }

    private LeaveRequest findLeaveRequestById(UUID id) {
        return leaveRequestRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "Leave request not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }

    private Employee findEmployeeById(UUID id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "Employee not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));
    }

    private void validateDates(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new CustomResponseException(
                    "End date cannot be before start date",
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    private LeaveRequestResponseDto mapToResponseDto(LeaveRequest leaveRequest) {
        Employee employee = leaveRequest.getEmployee();

        return new LeaveRequestResponseDto(
                leaveRequest.getId(),
                employee.getId(),
                employee.getFirstName() + " " + employee.getLastName(),
                leaveRequest.getStartDate(),
                leaveRequest.getEndDate(),
                leaveRequest.getReason(),
                leaveRequest.getStatus()
        );
    }
}