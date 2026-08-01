package com.smarttraining.courseservice.service;

import com.smarttraining.courseservice.client.UserClient; // We'll add this Feign client
import com.smarttraining.courseservice.dto.CourseDTO;
import com.smarttraining.courseservice.model.Course;
import com.smarttraining.courseservice.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service métier pour la gestion des cours.
 * Seul le formateur (TRAINER) peut créer, modifier ou supprimer ses cours.
 */
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserClient userClient; // Feign client to check trainer existence

    public CourseDTO createCourse(CourseDTO courseDTO) {
        if (courseDTO.getTrainerId() == null) {
            throw new RuntimeException("Trainer ID is required");
        }

        // Vérification Feign : le trainer doit exister dans user-service
        if (!userClient.existsById(courseDTO.getTrainerId())) {
            throw new RuntimeException("Trainer with ID " + courseDTO.getTrainerId() + " does not exist");
        }

        Course course = new Course();
        course.setTitle(courseDTO.getTitle());
        course.setDescription(courseDTO.getDescription());
        course.setTrainerId(courseDTO.getTrainerId());

        Course saved = courseRepository.save(course);
        return mapToDTO(saved);
    }

    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return mapToDTO(course);
    }

    public CourseDTO updateCourse(Long id, CourseDTO courseDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(courseDTO.getTitle());
        course.setDescription(courseDTO.getDescription());
        course.setTrainerId(courseDTO.getTrainerId());

        Course updated = courseRepository.save(course);
        return mapToDTO(updated);
    }

    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found");
        }
        courseRepository.deleteById(id);
    }

    private CourseDTO mapToDTO(Course course) {
        return new CourseDTO(course.getId(), course.getTitle(), course.getDescription(), course.getTrainerId());
    }
}