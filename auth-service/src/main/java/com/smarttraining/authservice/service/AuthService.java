package com.smarttraining.authservice.service;

import com.smarttraining.authservice.dto.AuthResponse;
import com.smarttraining.authservice.dto.AuthUserDTO;
import com.smarttraining.authservice.dto.LoginRequest;
import com.smarttraining.authservice.dto.RegisterRequest;
import com.smarttraining.authservice.model.Role;
import com.smarttraining.authservice.model.User;
import com.smarttraining.authservice.repository.UserRepository;
import com.smarttraining.authservice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // Public register → STUDENT ONLY - NO TOKEN returned
    public String register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.STUDENT); // FORCED TO STUDENT

        userRepository.save(user);

        return "Inscription réussie ! Connectez-vous pour obtenir votre token.";
    }

    // Login → token for everyone
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return new AuthResponse(jwtUtil.generateToken(user.getUsername(), user.getRole().name()));
    }

    // Create first ADMIN (one time) - returns token (special case)
    public AuthResponse bootstrapAdmin(RegisterRequest request) {
        if (userRepository.existsByRole(Role.ADMIN)) {
            throw new RuntimeException("Admin already exists. Use existing admin to create more.");
        }

        User admin = new User();
        admin.setUsername(request.getUsername());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setRole(Role.ADMIN);

        userRepository.save(admin);

        return new AuthResponse(jwtUtil.generateToken(admin.getUsername(), admin.getRole().name()));
    }

    // Protected: ADMIN creates TRAINER or another ADMIN - NO TOKEN returned
    public String createAccountForAdmin(RegisterRequest request, String role) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        // Validate role (only TRAINER or ADMIN allowed)
        Role newRole;
        try {
            newRole = Role.valueOf(role.toUpperCase());
            if (newRole == Role.STUDENT) {
                throw new RuntimeException("Cannot create STUDENT account here");
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role");
        }

        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole(newRole);

        userRepository.save(newUser);

        return "Compte créé avec succès ! L'utilisateur peut se connecter pour obtenir son token.";
    }

    public AuthUserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new AuthUserDTO(
                user.getId(),
                user.getUsername(),
                user.getRole().name()
        );
    }

}