# SmartTraining Microservices

A Spring Boot microservices-based training/e-learning platform, built with Spring Cloud (Eureka, Config Server, Gateway) and JWT-based authentication.

## Architecture

| Service            | Port | Responsibility                              |
|---------------------|------|----------------------------------------------|
| discovery-service    | 8761 | Eureka service registry                      |
| config-service        | 8888 | Centralized configuration server              |
| gateway-service       | 8080 | API Gateway, routes requests to services      |
| auth-service           | 8081 | Authentication, JWT issuance                  |
| user-service            | 8082 | User management                               |
| course-service          | 8083 | Course catalog                                |
| enrollment-service      | 8084 | Student course enrollments                    |

All business services register with Eureka and share a single JWT signing secret so tokens issued by `auth-service` are validated across the platform.

## Tech Stack

- Java 17
- Spring Boot 3.5.8
- Spring Cloud 2025.0.0 (Eureka, Config Server, OpenFeign)
- Spring Security + JWT (jjwt 0.11.5)
- Spring Data JPA + MySQL
- Maven

## Prerequisites

- JDK 17+
- Maven 3.9+ (or use the included `mvnw` wrapper)
- MySQL running locally (default expected on port `3307`)

## Running locally

Start services in this order:

```bash
# 1. Service registry
cd discovery-service && ./mvnw spring-boot:run

# 2. Config server
cd config-service && ./mvnw spring-boot:run

# 3. Business services (any order)
cd auth-service && ./mvnw spring-boot:run
cd user-service && ./mvnw spring-boot:run
cd course-service && ./mvnw spring-boot:run
cd enrollment-service && ./mvnw spring-boot:run

# 4. Gateway (entry point)
cd gateway-service && ./mvnw spring-boot:run
```

Each service auto-creates its database on first run via `createDatabaseIfNotExist=true`.

## Project structure

springboot-examen/
├── discovery-service/
├── config-service/
├── gateway-service/
├── auth-service/
├── user-service/
├── course-service/
├── enrollment-service/
└── README.md


## Status

Academic/learning project.