package com.example.employee_managment.abstracts;

import com.example.employee_managment.dtos.UserAccountRequestDto;
import com.example.employee_managment.dtos.UserAccountResponseDto;

import java.util.List;
import java.util.UUID;

public interface UserAccountService {

    List<UserAccountResponseDto> getAllUserAccounts();

    UserAccountResponseDto getUserAccountById(UUID id);

    UserAccountResponseDto createUserAccount(UserAccountRequestDto userAccountRequestDto);

    UserAccountResponseDto updateUserAccount(UUID id, UserAccountRequestDto userAccountRequestDto);

    void deleteUserAccount(UUID id);
}