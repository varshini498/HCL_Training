package com.hcl.auth.dto;

import com.hcl.auth.enums.Role;

public record LoginResponse(

        String token,
        String tokenType,
        Long userId,
        String fullName,
        String email,
        Role role

) {
}