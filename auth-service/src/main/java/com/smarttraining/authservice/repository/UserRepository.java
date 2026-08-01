package com.smarttraining.authservice.repository;

import com.smarttraining.authservice.model.Role;
import com.smarttraining.authservice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByRole(Role role);
}