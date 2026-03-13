package com.example.backendlearning.service;

import com.example.backendlearning.dto.UserDto;
import com.example.backendlearning.entity.User;
import com.example.backendlearning.exception.NotFoundException;
import com.example.backendlearning.mapper.UserMapper;
import com.example.backendlearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto findById(Long id) {
        log.info("Finding user with id: {}", id);
        return userMapper.toDto(
                userRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("User not found with id: " + id))
        );
    }

    @Override
    public UserDto create(User user) {
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public UserDto update(User user) {
        return userMapper.toDto(userRepository.update(user));
    }

    @Override
    public void delete(Long id) {
        userRepository.delete(id);
    }

    @Override
    public UserDto getUserByIdProcedure(Long id) {
        return userMapper.toDto(
                userRepository.getUserByIdProcedure(id)
                        .orElseThrow(() -> new NotFoundException("User not found with id: " + id))
        );
    }

    @Override
    public UserDto saveUserProcedure(User user) {
        return userMapper.toDto(userRepository.saveUserProcedure(user));
    }
}