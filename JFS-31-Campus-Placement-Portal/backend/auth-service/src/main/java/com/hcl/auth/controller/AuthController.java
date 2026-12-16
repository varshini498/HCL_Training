package com.hcl.auth.controller;

import com.hcl.auth.dto.ApiResponse;
import com.hcl.auth.dto.LoginRequest;
import com.hcl.auth.dto.LoginResponse;
import com.hcl.auth.dto.UserResponse;
import com.hcl.auth.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @Operation(
            summary = "Login to the portal",
            description = "Authenticates a user and generates a JWT token",
            security = {}
    )

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Login successful", response)
        );
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(
            @AuthenticationPrincipal Jwt jwt) {

        if (jwt == null || jwt.getSubject() == null) {
            throw new BadCredentialsException(
                    "Invalid authentication token");
        }

        Long userId;

        try {
            userId = Long.valueOf(jwt.getSubject());
        } catch (NumberFormatException e) {
            throw new BadCredentialsException(
                    "Invalid authentication token");
        }

        UserResponse response =
                authService.getCurrentUser(userId);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "User details retrieved successfully",
                        response)
        );
    }
}