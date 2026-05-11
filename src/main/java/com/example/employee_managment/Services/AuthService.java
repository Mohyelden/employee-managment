package com.example.employee_managment.Services;

import com.example.employee_managment.Config.JwtService;
import com.example.employee_managment.Reposotries.UserAccountRepo;
import com.example.employee_managment.Shared.CustomResponseException;
import com.example.employee_managment.dtos.AuthResponseDto;
import com.example.employee_managment.dtos.LoginRequestDto;
import com.example.employee_managment.dtos.RegisterRequestDto;
import com.example.employee_managment.entites.Employee;
import com.example.employee_managment.entites.UserAccount;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserAccountRepo userAccountRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtService jwtService;

    public AuthService(
            UserAccountRepo userAccountRepo,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            CustomUserDetailsService customUserDetailsService,
            JwtService jwtService
    ) {
        this.userAccountRepo = userAccountRepo;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.customUserDetailsService = customUserDetailsService;
        this.jwtService = jwtService;
    }

    public AuthResponseDto register(RegisterRequestDto registerRequestDto) {

        if (userAccountRepo.existsByUsername(registerRequestDto.username())) {
            throw new CustomResponseException("Username already exists", HttpStatus.CONFLICT);
        }

        UserAccount userAccount = new UserAccount();
        userAccount.setUsername(registerRequestDto.username());
        userAccount.setPassword(passwordEncoder.encode(registerRequestDto.password()));
        userAccount.setRole(registerRequestDto.role());
        userAccount.setEmployee(null);

        UserAccount savedUserAccount = userAccountRepo.save(userAccount);

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(savedUserAccount.getUsername());

        String token = jwtService.generateToken(userDetails);

        return mapToAuthResponse(savedUserAccount, token);
    }

    public AuthResponseDto login(LoginRequestDto loginRequestDto) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.username(),
                        loginRequestDto.password()
                )
        );

        UserAccount userAccount = userAccountRepo.findByUsername(loginRequestDto.username())
                .orElseThrow(() -> new CustomResponseException(
                        "User not found",
                        HttpStatus.NOT_FOUND
                ));

        UserDetails userDetails =
                customUserDetailsService.loadUserByUsername(userAccount.getUsername());

        String token = jwtService.generateToken(userDetails);

        return mapToAuthResponse(userAccount, token);
    }

    private AuthResponseDto mapToAuthResponse(UserAccount userAccount, String token) {
        Employee employee = userAccount.getEmployee();

        return new AuthResponseDto(
                userAccount.getId(),
                userAccount.getUsername(),
                userAccount.getRole(),
                employee != null ? employee.getId() : null,
                employee != null ? employee.getFirstName() + " " + employee.getLastName() : null,
                token
        );
    }
}