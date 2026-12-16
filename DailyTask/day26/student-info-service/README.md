# Day 26 – Spring Boot Fundamentals

## Project: Student Information Service

A simple Spring Boot REST API demonstrating application configuration, profiles, starters and auto-configuration.

## Concepts Implemented

- Spring Boot starters
- Auto-configuration
- Layered package structure
- Externalized YAML configuration
- @ConfigurationProperties
- Constructor dependency injection
- Conditional beans using @Profile
- Dev, test and prod profiles
- Spring Boot Actuator
- Spring Boot DevTools

## Technologies Used

- Java 21
- Spring Boot
- Maven
- REST API
- YAML

## API Endpoints

- GET /api/students/info
- GET /actuator/health
- GET /actuator/conditions (dev profile)

## Profile Configuration

| Profile | Port | Max Students |
|---|---|---|
| Dev | 8090 | 10 |
| Test | 8092 | 5 |
| Prod | 8091 | 1000 |

## Learning Outcome

Understood how Spring Boot simplifies application development through starters, auto-configuration, dependency injection and environment-specific configuration.