package com.smarttraining.gatewayservice.config;

import com.smarttraining.gatewayservice.security.JwtGatewayFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()

                // AUTH - PUBLIC
                .route("auth-service", r -> r.path("/auth/**")
                        .uri("lb://auth-service"))

                // USERS
                .route("user-service", r -> r.path("/users/**")
                        .uri("lb://user-service"))

                // COURSES
                .route("course-service", r -> r.path("/courses/**")
                        .uri("lb://course-service"))

                // ENROLLMENTS
                .route("enrollment-service", r -> r.path("/enrollments/**")
                        .uri("lb://enrollment-service"))

                .build();
    }
}

