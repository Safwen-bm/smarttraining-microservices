package com.smarttraining.authservice.controller;

import com.smarttraining.authservice.dto.AuthResponse;
import com.smarttraining.authservice.dto.AuthUserDTO;
import com.smarttraining.authservice.dto.LoginRequest;
import com.smarttraining.authservice.dto.RegisterRequest;
import com.smarttraining.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Public - STUDENT only - no token
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    // Public - login for everyone - returns token
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // Public - one time first ADMIN - returns token
    @PostMapping("/bootstrap-admin")
    public ResponseEntity<AuthResponse> bootstrapAdmin(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.bootstrapAdmin(request));
    }

    // Protected - ADMIN only - create TRAINER or ADMIN - no token
    @PostMapping("/create-account")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> createAccountForAdmin(@RequestBody RegisterRequest request, @RequestParam String role) {
        return ResponseEntity.ok(authService.createAccountForAdmin(request, role));
    }
    @GetMapping("/users/id/{id}")
    public ResponseEntity<AuthUserDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(authService.getUserById(id));
    }

}