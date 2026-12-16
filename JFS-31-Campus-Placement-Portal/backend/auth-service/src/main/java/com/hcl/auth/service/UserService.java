package com.hcl.auth.service;

import com.hcl.auth.dto.UserResponse;
import com.hcl.auth.entity.User;
import com.hcl.auth.enums.Role;
import com.hcl.auth.exception.ResourceNotFoundException;
import com.hcl.auth.repository.UserRepository;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hcl.auth.dto.PageResponse;
import com.hcl.auth.exception.BadRequestException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import com.hcl.auth.dto.UpdateUserRequest;
import java.util.List;

@Service
@Transactional(readOnly = true)
@PreAuthorize("hasRole('PLACEMENT_OFFICER')")
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponse getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId));

        return mapToResponse(user);
    }

    public List<UserResponse> getUsersByRole(Role role) {

        return userRepository.findByRole(role)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<UserResponse> getActiveUsers() {

        return userRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public long countUsersByRole(Role role) {

        return userRepository.countByRole(role);
    }

    public PageResponse<UserResponse> getPagedUsers(
            int page, int size) {

        if (page < 0) {
            throw new BadRequestException(
                    "Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new BadRequestException(
                    "Page size must be between 1 and 100");
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("userId").ascending()
        );

        Page<User> userPage = userRepository.findAll(pageable);

        return new PageResponse<>(
                userPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList(),
                userPage.getNumber(),
                userPage.getSize(),
                userPage.getTotalElements(),
                userPage.getTotalPages(),
                userPage.isFirst(),
                userPage.isLast()
        );
    }

    @Transactional
    public UserResponse updateUser(
            Long userId,
            UpdateUserRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId
                        ));

        user.setFullName(request.fullName().trim());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }
    @Transactional
    public void deactivateUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + userId
                        ));

        if (user.getRole() == Role.PLACEMENT_OFFICER) {
            throw new BadRequestException(
                    "Placement officer account cannot be deactivated"
            );
        }

        user.setActive(false);

        userRepository.save(user);
    }

    private UserResponse mapToResponse(User user) {

        return new UserResponse(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.isActive()
        );
    }
}