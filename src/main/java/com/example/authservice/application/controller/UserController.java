package com.example.authservice.application.controller;

import com.example.authservice.application.dto.request.UserCreateRequest;
import com.example.authservice.application.dto.request.UserUpdateRequest;
import com.example.authservice.application.dto.response.UserResponse;
import com.example.authservice.application.mapper.UserMapper;
import com.example.authservice.application.service.UserService;
import com.example.authservice.domain.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserCreateRequest dto) {
        log.info("Creating user: {}", dto.email());

        User user = userService.create(userMapper.toEntity(dto));

        log.info("User created successfully: {}", user.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toResponse(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getById(@PathVariable UUID id) {
        log.debug("Fetching user with id={}", id);

        User user = userService.getById(id);

        log.debug("User fetched successfully: {}", id);

        return ResponseEntity.ok(userMapper.toResponse(user));
    }

    @GetMapping
    public ResponseEntity<Page<UserResponse>> listUsers(Pageable pageable) {
        log.debug("Listing users page={} size={}", pageable.getPageNumber(), pageable.getPageSize());

        Page<User> users = userService.findAll(pageable);

        log.debug("Users successfully listed, page={} size={}", pageable.getPageNumber(), pageable.getPageSize());

        Page<UserResponse> response = users.map(userMapper::toResponse);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(@PathVariable UUID id, @RequestBody @Valid UserUpdateRequest dto){
        log.info("Updating user: {}", id);

        userService.updateUser(id, dto);

        log.info("User update performed successfully: {}", id );

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id) {
        log.info("Deleting user: {}", id);

        userService.deleteById(id);

        log.info("User successfully deleted: {}", id);
        return ResponseEntity.noContent().build();
    }

}

/*


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable UUID id) {
        return ResponseEntity.ok("Excluir usuário: " + id);
    }
*
* */
