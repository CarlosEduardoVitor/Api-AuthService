package com.example.authservice.application.mapper;

import com.example.authservice.application.dto.request.UserCreateRequest;
import com.example.authservice.application.dto.request.UserUpdateRequest;
import com.example.authservice.application.dto.response.UserResponse;
import com.example.authservice.domain.entity.User;
import com.example.authservice.domain.enums.Role;
import org.mapstruct.*;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User toEntity(UserCreateRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    void updateEntity(UserUpdateRequest request, @MappingTarget User user);

    UserResponse toResponse(User user);

    default Set<Role> mapRoles(Set<String> roles) {
        if (roles == null || roles.isEmpty()) return Collections.emptySet();
        return roles.stream()
                .map(r -> Role.valueOf(r.toUpperCase()))
                .collect(Collectors.toSet());
    }
}

