package com.engineai.finance.user.service;

import com.engineai.finance.user.dto.UserCreateRequest;
import com.engineai.finance.user.dto.UserResponse;
import com.engineai.finance.user.dto.UserUpdateRequest;
import com.engineai.finance.user.entity.User;
import com.engineai.finance.user.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE
    @Override
    public UserResponse create(UserCreateRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("EMAIL_ALREADY_EXISTS");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setStatus("ACTIVE"); // obligatorio por tu tabla

        User saved = userRepository.save(user);

        return new UserResponse(
                saved.getId(),
                saved.getEmail(),
                saved.getStatus(),
                saved.getCreatedAt() != null ? saved.getCreatedAt().toString() : null
        );
    }

    // READ BY ID
    @Override
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("USER_NOT_FOUND"));

        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getStatus(),
                user.getCreatedAt() != null ? user.getCreatedAt().toString() : null
        );
    }

    // READ ALL
    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(
                        u.getId(),
                        u.getEmail(),
                        u.getStatus(),
                        u.getCreatedAt() != null ? u.getCreatedAt().toString() : null
                ))
                .collect(Collectors.toList());
    }

    // UPDATE (solo email por ahora)
    @Override
    public UserResponse update(Long id, UserUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("USER_NOT_FOUND"));

        if (!user.getEmail().equalsIgnoreCase(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("EMAIL_ALREADY_EXISTS");
        }

        user.setEmail(request.getEmail());
        User updated = userRepository.save(user);

        return new UserResponse(
                updated.getId(),
                updated.getEmail(),
                updated.getStatus(),
                updated.getCreatedAt() != null ? updated.getCreatedAt().toString() : null
        );
    }

    // DELETE
    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("USER_NOT_FOUND");
        }
        userRepository.deleteById(id);
    }
}