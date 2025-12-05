package com.example.authservice.application.service;

import com.example.authservice.application.dto.request.UserUpdateRequest;
import com.example.authservice.application.mapper.UserMapper;
import com.example.authservice.domain.entity.User;
import com.example.authservice.domain.exception.BadRequestException;
import com.example.authservice.domain.exception.ConflictException;
import com.example.authservice.domain.exception.NotFoundException;
import com.example.authservice.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional
    public User create(User entity) {

        if (userRepository.existsByEmail(entity.getEmail())) {
            throw new ConflictException("Email already in use.");
        }

        return userRepository.save(entity);
    }

    @Transactional(readOnly = true)
    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "User with id: " + id + " not found."
                ));
    }

    @Transactional(readOnly = true)
    public Page<User> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Transactional
    public User updateUser(UUID id, UserUpdateRequest dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id: " + id + " not found."));

        // Senha inválida
        if (dto.password() != null && dto.password().length() < 8) {
            throw new BadRequestException("Password must contain at least 8 characters.");
        }

        userMapper.updateEntity(dto, user);
        return userRepository.save(user);
    }

    @Transactional
    public void deleteById(UUID id) {
        int deleted = userRepository.deleteByIdReturningCount(id);

        if (deleted == 0) {
            throw new NotFoundException("User with id: " + id + " not found.");
        }
    }
}
