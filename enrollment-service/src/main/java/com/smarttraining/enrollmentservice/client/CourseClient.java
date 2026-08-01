package com.smarttraining.enrollmentservice.client;

import com.smarttraining.enrollmentservice.config.FeignClientConfig;
import com.smarttraining.enrollmentservice.dto.external.CourseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "course-service", configuration = FeignClientConfig.class)
public interface CourseClient {

    @GetMapping("/courses/{id}")
    ResponseEntity<CourseDTO> getCourseById(@PathVariable("id") Long id);
}