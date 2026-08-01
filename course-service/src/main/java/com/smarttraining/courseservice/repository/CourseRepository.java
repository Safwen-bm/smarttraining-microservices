package com.smarttraining.courseservice.repository;

import com.smarttraining.courseservice.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}