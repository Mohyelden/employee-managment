package com.example.employee_managment.Controllers;

import com.example.employee_managment.Shared.GlobalResponse;
import com.example.employee_managment.abstracts.UserAccountService;
import com.example.employee_managment.dtos.UserAccountRequestDto;
import com.example.employee_managment.dtos.UserAccountResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user-accounts")
public class UserAccountController {

    private final UserAccountService userAccountService;

    public UserAccountController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<UserAccountResponseDto>>> getAllUserAccounts() {
        List<UserAccountResponseDto> userAccounts = userAccountService.getAllUserAccounts();

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "User accounts fetched successfully",
                        userAccounts,
                        HttpStatus.OK.value()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<UserAccountResponseDto>> getUserAccountById(
            @PathVariable UUID id
    ) {
        UserAccountResponseDto userAccount = userAccountService.getUserAccountById(id);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "User account fetched successfully",
                        userAccount,
                        HttpStatus.OK.value()
                )
        );
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<UserAccountResponseDto>> createUserAccount(
            @Valid @RequestBody UserAccountRequestDto userAccountRequestDto
    ) {
        UserAccountResponseDto createdUserAccount =
                userAccountService.createUserAccount(userAccountRequestDto);

        return ResponseEntity
                .created(URI.create("/user-accounts/" + createdUserAccount.id()))
                .body(
                        GlobalResponse.success(
                                "User account created successfully",
                                createdUserAccount,
                                HttpStatus.CREATED.value()
                        )
                );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalResponse<UserAccountResponseDto>> updateUserAccount(
            @PathVariable UUID id,
            @Valid @RequestBody UserAccountRequestDto userAccountRequestDto
    ) {
        UserAccountResponseDto updatedUserAccount =
                userAccountService.updateUserAccount(id, userAccountRequestDto);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "User account updated successfully",
                        updatedUserAccount,
                        HttpStatus.OK.value()
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserAccount(@PathVariable UUID id) {
        userAccountService.deleteUserAccount(id);
        return ResponseEntity.noContent().build();
    }
}