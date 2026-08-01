package com.smarttraining.enrollmentservice.service;

import com.smarttraining.enrollmentservice.client.AuthClient;
import com.smarttraining.enrollmentservice.client.CourseClient;
import com.smarttraining.enrollmentservice.dto.EnrollmentDTO;
import com.smarttraining.enrollmentservice.dto.external.AuthUserDTO;
import com.smarttraining.enrollmentservice.dto.external.CourseDTO;
import com.smarttraining.enrollmentservice.model.Enrollment;
import com.smarttraining.enrollmentservice.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 * Service métier pour les inscriptions.
 * Vérifie l'existence de l'étudiant dans auth-service et du cours dans course-service.
 * Assure que l'utilisateur est un STUDENT.
 */
@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final AuthClient authClient;
    private final CourseClient courseClient;

    public EnrollmentDTO enrollStudent(EnrollmentDTO enrollmentDTO) {
        Long userId = enrollmentDTO.getUserId();
        Long courseId = enrollmentDTO.getCourseId();

        // Vérification étudiant dans auth-service (où les students sont)
        ResponseEntity<AuthUserDTO> userResponse = authClient.getUserById(userId);
        if (userResponse.getBody() == null || !userResponse.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Student with ID " + userId + " does not exist");
        }
        AuthUserDTO user = userResponse.getBody();
        if (!"STUDENT".equals(user.getRole())) {
            throw new RuntimeException("Only students can enroll in courses");
        }

        // Vérification cours
        ResponseEntity<CourseDTO> courseResponse = courseClient.getCourseById(courseId);
        if (courseResponse.getBody() == null || !courseResponse.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Course with ID " + courseId + " does not exist");
        }

        // Vérification doublon
        if (enrollmentRepository.findByUserIdAndCourseId(userId, courseId).isPresent()) {
            throw new RuntimeException("Student already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setUserId(userId);
        enrollment.setCourseId(courseId);

        Enrollment saved = enrollmentRepository.save(enrollment);
        return mapToDTO(saved);
    }

    public Iterable<EnrollmentDTO> getAllEnrollments() {
        return enrollmentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public EnrollmentDTO getEnrollmentById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        return mapToDTO(enrollment);
    }

    private EnrollmentDTO mapToDTO(Enrollment enrollment) {
        return new EnrollmentDTO(
                enrollment.getId(),
                enrollment.getUserId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate()
        );
    }
}