# Assignment 7 – Spring Security and JWT

## Objective

Implement JWT-based authentication and role-based authorization using Spring Security.

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- JWT
- Maven
- Postman

## Features

- Public and protected endpoints
- JWT-based authentication
- ADMIN and STUDENT role-based authorization
- Token expiry and signature validation

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | /auth/login | Public |
| GET | /api/public | Public |
| GET | /api/admin | ADMIN |
| GET | /api/student | STUDENT |

## Test Credentials

| Username | Password | Role |
|---|---|---|
| admin | Admin@123 | ADMIN |
| student | Student@123 | STUDENT |

These credentials are for testing purposes only.