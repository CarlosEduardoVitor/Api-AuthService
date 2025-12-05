package com.example.authservice.application.dto.response;

import com.example.authservice.domain.enums.Role;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String email,
        Set<Role> roles,
        Instant createdAt,
        Instant updatedAt
) {}