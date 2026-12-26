package com.hcl.books.controller;

import com.hcl.books.dto.LoginRequest;
import com.hcl.books.dto.RefreshRequest;
import com.hcl.books.dto.TokenResponse;
import com.hcl.books.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(
            @Valid @RequestBody RefreshRequest request) {

        return ResponseEntity.ok(
                authService.refresh(request.refreshToken())
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @RequestHeader(
                value = "Authorization",
                required = false
            ) String authHeader,
            @Valid @RequestBody RefreshRequest request) {

        if (authHeader == null
                || !authHeader.startsWith("Bearer ")) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Bearer token is required"
            );
        }

        String accessToken = authHeader.substring(7);

        authService.logout(
                accessToken,
                request.refreshToken()
        );

        return ResponseEntity.noContent().build();
    }
}