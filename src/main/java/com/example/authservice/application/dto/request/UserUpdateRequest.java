package com.example.authservice.application.dto.request;

import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @Size(max = 100, message = "Name can not exceed 100 characters")
        String name,

        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password
) {}
