package com.smarttraining.enrollmentservice.controller;

import com.smarttraining.enrollmentservice.dto.EnrollmentDTO;
import com.smarttraining.enrollmentservice.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur pour la gestion des inscriptions.
 * Inscription réservée aux étudiants.
 * Consultation publique.
 */
@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    /**
     * Inscription d'un étudiant à un cours.
     * Réservé aux utilisateurs avec rôle STUDENT.
     */
    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<EnrollmentDTO> enroll(@Valid @RequestBody EnrollmentDTO enrollmentDTO) {
        return ResponseEntity.ok(enrollmentService.enrollStudent(enrollmentDTO));
    }

    /**
     * Liste toutes les inscriptions (public).
     */
    @GetMapping
    public ResponseEntity<Iterable<EnrollmentDTO>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }

    /**
     * Récupère une inscription par ID (public).
     */
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentDTO> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(enrollmentService.getEnrollmentById(id));
    }
}