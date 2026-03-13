package com.example.backendlearning.service;

import com.example.backendlearning.dto.UserDto;
import com.example.backendlearning.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserDto> findAll();
    UserDto findById(Long id);
    UserDto create(User user);
    UserDto update(User user);
    void delete(Long id);
    UserDto getUserByIdProcedure(Long id);
    UserDto saveUserProcedure(User user);
}