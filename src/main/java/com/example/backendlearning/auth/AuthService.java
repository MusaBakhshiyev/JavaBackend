package com.example.backendlearning.auth;

import com.example.backendlearning.auth.dto.AuthResponse;
import com.example.backendlearning.auth.dto.LoginRequest;
import com.example.backendlearning.auth.dto.RegisterRequest;
import com.example.backendlearning.entity.Role;
import com.example.backendlearning.entity.User;
import com.example.backendlearning.exception.NotFoundException;
import com.example.backendlearning.repository.RoleRepository;
import com.example.backendlearning.repository.UserRepository;
import com.example.backendlearning.security.JwtService;
import com.example.backendlearning.security.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final RoleRepository roleRepository;

    public AuthResponse register(RegisterRequest request) {
        log.info("Registering user with email: {}", request.getEmail());

        Role role = roleRepository.findByName(
                request.getRole() != null ? request.getRole() : "ROLE_USER"
        ).orElseThrow(() -> new NotFoundException("Role not found"));

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(new ArrayList<>())
                .build();

        User savedUser = userRepository.save(user);

        // 3. Assign role to user
        roleRepository.assignRoleToUser(savedUser.getId(), role.getId());

        // 4. Set roles on user object for token generation
        savedUser.setRoles(List.of(role));

        // 5. Generate token
        String token = jwtService.generateToken(savedUser);
        log.info("User registered successfully: {}", request.getEmail());
        return AuthResponse.builder().token(token).build();
    }

    public AuthResponse login(LoginRequest request) {
        log.info("Login attempt for email: {}", request.getEmail());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = (User) userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(user);
        log.info("User logged in successfully: {}", request.getEmail());
        return AuthResponse.builder().token(token).build();
    }
}