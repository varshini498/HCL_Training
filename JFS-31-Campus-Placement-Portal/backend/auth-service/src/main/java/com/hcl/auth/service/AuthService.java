package com.hcl.auth.service;

import com.hcl.auth.dto.LoginRequest;
import com.hcl.auth.dto.LoginResponse;
import com.hcl.auth.dto.UserResponse;
import com.hcl.auth.entity.User;
import com.hcl.auth.repository.UserRepository;
import com.hcl.auth.security.JwtService;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final String dummyPasswordHash;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

        this.dummyPasswordHash =
                passwordEncoder.encode(
                        java.util.UUID.randomUUID().toString());
    }

    public LoginResponse login(LoginRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        User user = userRepository
                .findByEmail(email)
                .orElse(null);

        String passwordHash =
                user != null && user.isActive()
                        ? user.getPasswordHash()
                        : dummyPasswordHash;

        boolean passwordValid = passwordEncoder.matches(
                request.password(),
                passwordHash
        );

        if (user == null ||
                !user.isActive() ||
                !passwordValid) {

            throw new BadCredentialsException(
                    "Invalid email or password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponse(
                token,
                "Bearer",
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }

    public UserResponse getCurrentUser(Long userId) {

        User user = userRepository.findById(userId)
                .filter(User::isActive)
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid or inactive account"));

        return new UserResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.isActive()
        );
    }
}