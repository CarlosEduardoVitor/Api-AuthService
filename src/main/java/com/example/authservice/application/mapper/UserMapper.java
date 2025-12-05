package com.example.authservice.application.mapper;

import com.example.authservice.application.dto.request.UserCreateRequest;
import com.example.authservice.application.dto.request.UserUpdateRequest;
import com.example.authservice.application.dto.response.UserResponse;
import com.example.authservice.domain.entity.User;
import com.example.authservice.domain.enums.Role;
import org.mapstruct.*;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Create
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "roles", expression = "java(mapRoles(request.roles()))")
    User toEntity(UserCreateRequest request);

    // Update
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(UserUpdateRequest request, @MappingTarget User user);

    // Response
    UserResponse toResponse(User user);

    // Role String -> Role Enum
    default Set<Role> mapRoles(Set<String> roles) {
        if (roles == null) return new java.util.HashSet<>();
        return roles.stream()
                .map(r -> Role.valueOf(r.toUpperCase()))
                .collect(java.util.stream.Collectors.toSet());
    }
}
