package com.example.employee_managment.Config;

import com.example.employee_managment.Services.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;
    private final JwtAuthFilter jwtAuthFilter;
    private final PasswordEncoder passwordEncoder;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;
    private final CorsConfigurationSource corsConfigurationSource;

    public SecurityConfig(
            CustomUserDetailsService customUserDetailsService,
            JwtAuthFilter jwtAuthFilter,
            PasswordEncoder passwordEncoder,
            JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,
            JwtAccessDeniedHandler jwtAccessDeniedHandler,
            CorsConfigurationSource corsConfigurationSource
    ) {
        this.customUserDetailsService = customUserDetailsService;
        this.jwtAuthFilter = jwtAuthFilter;
        this.passwordEncoder = passwordEncoder;
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
        this.jwtAccessDeniedHandler = jwtAccessDeniedHandler;
        this.corsConfigurationSource = corsConfigurationSource;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler)
                )

                .authorizeHttpRequests(auth -> auth

                        // Allow preflight CORS requests
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Public auth endpoints
                        .requestMatchers("/auth/register", "/auth/login").permitAll()

                        // User accounts: ADMIN only
                        .requestMatchers("/user-accounts/**").hasRole("ADMIN")

                        // Departments
                        .requestMatchers(HttpMethod.GET, "/department/**")
                        .hasAnyRole("ADMIN", "HR", "EMPLOYEE")

                        .requestMatchers(HttpMethod.POST, "/department/**")
                        .hasAnyRole("ADMIN", "HR")

                        .requestMatchers(HttpMethod.PUT, "/department/**")
                        .hasAnyRole("ADMIN", "HR")

                        .requestMatchers(HttpMethod.DELETE, "/department/**")
                        .hasRole("ADMIN")

                        // Employees
                        .requestMatchers(HttpMethod.GET, "/employee/**")
                        .hasAnyRole("ADMIN", "HR", "EMPLOYEE")

                        .requestMatchers(HttpMethod.POST, "/employee/**")
                        .hasAnyRole("ADMIN", "HR")

                        .requestMatchers(HttpMethod.PUT, "/employee/**")
                        .hasAnyRole("ADMIN", "HR")

                        .requestMatchers(HttpMethod.DELETE, "/employee/**")
                        .hasRole("ADMIN")

                        // Leave requests
                        .requestMatchers(HttpMethod.GET, "/leave-requests/**")
                        .hasAnyRole("ADMIN", "HR", "EMPLOYEE")

                        .requestMatchers(HttpMethod.POST, "/leave-requests/**")
                        .hasAnyRole("ADMIN", "HR", "EMPLOYEE")

                        .requestMatchers(HttpMethod.PUT, "/leave-requests/**")
                        .hasAnyRole("ADMIN", "HR")

                        .requestMatchers(HttpMethod.DELETE, "/leave-requests/**")
                        .hasRole("ADMIN")

                        // Any other request requires login
                        .anyRequest().authenticated()
                )

                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration
    ) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}