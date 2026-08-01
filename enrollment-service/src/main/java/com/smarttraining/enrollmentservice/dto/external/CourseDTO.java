package com.smarttraining.enrollmentservice.dto.external;

import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private Long trainerId;
}