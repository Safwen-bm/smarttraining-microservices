package com.smarttraining.enrollmentservice.client;

import com.smarttraining.enrollmentservice.config.FeignClientConfig;
import com.smarttraining.enrollmentservice.dto.external.AuthUserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "auth-service")
public interface AuthClient {

    @GetMapping("/auth/users/id/{id}")
    ResponseEntity<AuthUserDTO> getUserById(@PathVariable("id") Long id);
}