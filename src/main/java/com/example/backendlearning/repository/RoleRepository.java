package com.example.backendlearning.repository;

import com.example.backendlearning.entity.Role;

import java.util.List;
import java.util.Optional;

public interface RoleRepository {
    List<Role> findRolesByUserId(Long userId);
    Optional<Role> findByName(String name);
    void assignRoleToUser(Long userId, Long roleId);
}
