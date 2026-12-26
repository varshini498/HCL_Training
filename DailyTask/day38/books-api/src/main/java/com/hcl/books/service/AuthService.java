package com.hcl.books.service;

import com.hcl.books.dto.LoginRequest;
import com.hcl.books.dto.TokenResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Value("${jwt.access-expiration}")
    private long accessExpiration;

    public AuthService(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    public TokenResponse login(LoginRequest request) {

        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.username(),
                    request.password()
                )
            );
        } catch (AuthenticationException e) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid username or password"
            );
        }

        return generateTokens(request.username());
    }

    public synchronized TokenResponse refresh(String refreshToken) {

        if (!jwtService.isTokenValid(refreshToken, "refresh")) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid or expired refresh token"
            );
        }

        String username =
                jwtService.extractUsername(refreshToken);

        userDetailsService.loadUserByUsername(username);

        jwtService.revokeToken(refreshToken);

        return generateTokens(username);
    }

    public synchronized void logout(
            String accessToken, String refreshToken) {

        if (!jwtService.isTokenValid(accessToken, "access")
                || !jwtService.isTokenValid(refreshToken, "refresh")) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid or expired token"
            );
        }

        String accessUsername =
                jwtService.extractUsername(accessToken);

        String refreshUsername =
                jwtService.extractUsername(refreshToken);

        if (!accessUsername.equals(refreshUsername)) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Token ownership mismatch"
            );
        }

        jwtService.revokeToken(accessToken);
        jwtService.revokeToken(refreshToken);
    }

    private TokenResponse generateTokens(String username) {

        return new TokenResponse(
            jwtService.generateAccessToken(username),
            jwtService.generateRefreshToken(username),
            "Bearer",
            accessExpiration / 1000
        );
    }
}