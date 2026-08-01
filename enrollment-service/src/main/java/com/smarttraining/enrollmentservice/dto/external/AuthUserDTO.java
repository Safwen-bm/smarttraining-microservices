package com.smarttraining.enrollmentservice.dto.external;

import lombok.Data;

@Data
public class AuthUserDTO {
    private Long id;
    private String username;
    private String role;
}