package com.example.authservice.application.dto.request;


import com.example.authservice.domain.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Set;

public record UserCreateRequest (

        @NotBlank(message = "Name cannot be blank")
        @Size(max = 100, message = "Name can not exceed 100 characters")
        String name,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "It has to be a valid email")
        @Size(max = 120, message = "Email can not exceed 120 characters")
        String email,

        @NotBlank(message = "Password cannot be blank")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password,

        @NotNull(message = "Roles cannot be null")
        Set<Role> roles
) {}
