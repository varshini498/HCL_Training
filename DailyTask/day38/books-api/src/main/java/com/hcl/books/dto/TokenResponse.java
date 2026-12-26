package com.hcl.books.dto;

public record TokenResponse(

    String accessToken,
    String refreshToken,
    String tokenType,
    long expiresIn

) {}