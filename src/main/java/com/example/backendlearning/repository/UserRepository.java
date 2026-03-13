package com.example.backendlearning.repository;

import com.example.backendlearning.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findAll();
    Optional<User> findById(Long id);
    User save(User user);
    User update(User user);
    void delete(Long id);
    Optional<User> getUserByIdProcedure(Long id);
    User saveUserProcedure(User user);
    Optional<User> findByEmail(String email);
}
