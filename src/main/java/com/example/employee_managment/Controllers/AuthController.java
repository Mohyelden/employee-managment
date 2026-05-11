package com.example.employee_managment.Controllers;

import com.example.employee_managment.Shared.GlobalResponse;
import com.example.employee_managment.Services.AuthService;
import com.example.employee_managment.dtos.AuthResponseDto;
import com.example.employee_managment.dtos.LoginRequestDto;
import com.example.employee_managment.dtos.RegisterRequestDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<GlobalResponse<AuthResponseDto>> register(
            @Valid @RequestBody RegisterRequestDto registerRequestDto
    ) {
        AuthResponseDto response = authService.register(registerRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                GlobalResponse.success(
                        "User registered successfully",
                        response,
                        HttpStatus.CREATED.value()
                )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<GlobalResponse<AuthResponseDto>> login(
            @Valid @RequestBody LoginRequestDto loginRequestDto
    ) {
        AuthResponseDto response = authService.login(loginRequestDto);

        return ResponseEntity.ok(
                GlobalResponse.success(
                        "Login successful",
                        response,
                        HttpStatus.OK.value()
                )
        );
    }
}