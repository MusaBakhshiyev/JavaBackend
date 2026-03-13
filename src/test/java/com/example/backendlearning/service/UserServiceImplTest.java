package com.example.backendlearning.service;

import com.example.backendlearning.dto.UserDto;
import com.example.backendlearning.entity.Role;
import com.example.backendlearning.entity.User;
import com.example.backendlearning.exception.NotFoundException;
import com.example.backendlearning.mapper.UserMapper;
import com.example.backendlearning.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private UserDto userDto;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john@email.com")
                .password("encoded_password")
                .roles(List.of(new Role(1L, "ROLE_USER")))
                .build();

        userDto = UserDto.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john@email.com")
                .roles(List.of("ROLE_USER"))
                .build();
    }

    @Test
    void shouldReturnAllUsers() {
        // ARRANGE
        when(userRepository.findAll()).thenReturn(List.of(user));
        when(userMapper.toDto(user)).thenReturn(userDto);

        // ACT
        List<UserDto> result = userService.findAll();

        // ASSERT
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("John");
        assertThat(result.get(0).getEmail()).isEqualTo("john@email.com");
        verify(userRepository).findAll();
    }

}