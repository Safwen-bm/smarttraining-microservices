package com.smarttraining.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthUserDTO {
    private Long id;
    private String username;
    private String role;
}
