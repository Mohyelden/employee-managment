package com.example.employee_managment.Services;

import com.example.employee_managment.Reposotries.EmployeeRepo;
import com.example.employee_managment.Reposotries.UserAccountRepo;
import com.example.employee_managment.Shared.CustomResponseException;
import com.example.employee_managment.abstracts.UserAccountService;
import com.example.employee_managment.dtos.UserAccountRequestDto;
import com.example.employee_managment.dtos.UserAccountResponseDto;
import com.example.employee_managment.entites.Employee;
import com.example.employee_managment.entites.UserAccount;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepo userAccountRepo;
    private final EmployeeRepo employeeRepo;
    private final PasswordEncoder passwordEncoder;

    public UserAccountServiceImpl(
            UserAccountRepo userAccountRepo,
            EmployeeRepo employeeRepo,
            PasswordEncoder passwordEncoder
    ) {
        this.userAccountRepo = userAccountRepo;
        this.employeeRepo = employeeRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserAccountResponseDto> getAllUserAccounts() {
        return userAccountRepo.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public UserAccountResponseDto getUserAccountById(UUID id) {
        UserAccount userAccount = findUserAccountById(id);
        return mapToResponseDto(userAccount);
    }

    @Override
    public UserAccountResponseDto createUserAccount(UserAccountRequestDto userAccountRequestDto) {

        if (userAccountRepo.existsByUsername(userAccountRequestDto.username())) {
            throw new CustomResponseException("Username already exists", HttpStatus.CONFLICT);
        }

        Employee employee = findEmployeeById(userAccountRequestDto.employeeId());

        if (userAccountRepo.existsByEmployeeId(userAccountRequestDto.employeeId())) {
            throw new CustomResponseException("This employee already has a user account", HttpStatus.CONFLICT);
        }

        UserAccount userAccount = new UserAccount();
        userAccount.setUsername(userAccountRequestDto.username());
        userAccount.setPassword(passwordEncoder.encode(userAccountRequestDto.password()));
        userAccount.setRole(userAccountRequestDto.role());
        userAccount.setEmployee(employee);

        UserAccount savedUserAccount = userAccountRepo.save(userAccount);

        return mapToResponseDto(savedUserAccount);
    }

    @Override
    public UserAccountResponseDto updateUserAccount(UUID id, UserAccountRequestDto userAccountRequestDto) {

        UserAccount userAccount = findUserAccountById(id);

        if (userAccountRepo.existsByUsernameAndIdNot(userAccountRequestDto.username(), id)) {
            throw new CustomResponseException("Username already exists", HttpStatus.CONFLICT);
        }

        Employee employee = findEmployeeById(userAccountRequestDto.employeeId());

        if (userAccountRepo.existsByEmployeeIdAndIdNot(userAccountRequestDto.employeeId(), id)) {
            throw new CustomResponseException("This employee already has another user account", HttpStatus.CONFLICT);
        }

        userAccount.setUsername(userAccountRequestDto.username());
        userAccount.setPassword(passwordEncoder.encode(userAccountRequestDto.password()));
        userAccount.setRole(userAccountRequestDto.role());
        userAccount.setEmployee(employee);

        UserAccount updatedUserAccount = userAccountRepo.save(userAccount);

        return mapToResponseDto(updatedUserAccount);
    }

    @Override
    public void deleteUserAccount(UUID id) {
        UserAccount userAccount = findUserAccountById(id);
        userAccountRepo.delete(userAccount);
    }

    private UserAccount findUserAccountById(UUID id) {
        return userAccountRepo.findById(id)
                .orElseThrow(() -> new CustomResponseException(
                        "User account not found with id: " + id,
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

    private UserAccountResponseDto mapToResponseDto(UserAccount userAccount) {
        Employee employee = userAccount.getEmployee();

        return new UserAccountResponseDto(
                userAccount.getId(),
                userAccount.getUsername(),
                userAccount.getRole(),
                employee != null ? employee.getId() : null,
                employee != null ? employee.getFirstName() + " " + employee.getLastName() : null
        );
    }
}