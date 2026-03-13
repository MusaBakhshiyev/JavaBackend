package com.example.backendlearning.controller;

import com.example.backendlearning.dto.ApiResponse;
import com.example.backendlearning.dto.UserDto;
import com.example.backendlearning.entity.User;
import com.example.backendlearning.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDto>>> getAllUsers() {
        return ResponseEntity.ok(ApiResponse.success(userService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(userService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserDto>> createUser(@RequestBody User user) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(userService.create(user)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserDto>> updateUser(@PathVariable Long id,
                                                           @RequestBody User user) {
        user.setId(id);
        return ResponseEntity.ok(ApiResponse.success(userService.update(user)));
    }

    @GetMapping("/procedure/{id}")
    public ResponseEntity<ApiResponse<UserDto>> getUserByProcedure(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUserByIdProcedure(id)));
    }

    @PostMapping("/procedure")
    public ResponseEntity<ApiResponse<UserDto>> saveUserProcedure(@RequestBody User user) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(userService.saveUserProcedure(user)));
    }
}