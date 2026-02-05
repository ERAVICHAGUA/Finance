package com.engineai.finance.user.service;

import com.engineai.finance.user.dto.UserCreateRequest;
import com.engineai.finance.user.dto.UserResponse;
import com.engineai.finance.user.dto.UserUpdateRequest;

import java.util.List;

public interface UserService {
    UserResponse create(UserCreateRequest request);
    UserResponse getById(Long id);
    List<UserResponse> getAll();
    UserResponse update(Long id, UserUpdateRequest request);
    void delete(Long id);
}