package com.hcl.auth.dto;

import com.hcl.auth.enums.Role;

public record UserResponse(

        Long userId,
        String fullName,
        String email,
        Role role,
        boolean active

) {
}