package com.hcl.auth.controller;

import com.hcl.auth.dto.ApiResponse;
import com.hcl.auth.dto.UserResponse;
import com.hcl.auth.enums.Role;
import com.hcl.auth.service.UserService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hcl.auth.dto.PageResponse;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import com.hcl.auth.dto.UpdateUserRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>>
    getAllUsers() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Users retrieved successfully",
                        userService.getAllUsers()
                )
        );
    }
    @GetMapping("/paged")
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>>
    getPagedUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        PageResponse<UserResponse> response =
                userService.getPagedUsers(page, size);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Users retrieved successfully",
                        response
                )
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>>
    getUserById(@PathVariable Long userId) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "User retrieved successfully",
                        userService.getUserById(userId)
                )
        );
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<ApiResponse<List<UserResponse>>>
    getUsersByRole(@PathVariable Role role) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Users retrieved successfully",
                        userService.getUsersByRole(role)
                )
        );
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserResponse>>>
    getActiveUsers() {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Active users retrieved successfully",
                        userService.getActiveUsers()
                )
        );
    }

    @GetMapping("/count/{role}")
    public ResponseEntity<ApiResponse<Long>>
    countUsersByRole(@PathVariable Role role) {

        return ResponseEntity.ok(
                ApiResponse.success(
                        "User count retrieved successfully",
                        userService.countUsersByRole(role)
                )
        );
    }
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserRequest request) {

        UserResponse response = userService.updateUser(userId, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "User updated successfully",
                        response
                )
        );
    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deactivateUser(
            @PathVariable Long userId) {

        userService.deactivateUser(userId);

        return ResponseEntity.noContent().build();
    }
}