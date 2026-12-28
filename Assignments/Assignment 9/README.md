# Assignment 9 – Logging and Monitoring

## Objective

Implement SLF4J logging in a Spring Boot application with appropriate log levels, correlation identifiers and sanitized logs.

## Technologies Used

- Java 21
- Spring Boot
- SLF4J
- Logback
- MDC
- Maven

## Features Implemented

- INFO logging for application startup and successful operations.
- WARN logging for validation failures.
- ERROR logging for simulated service failures.
- Unique request identifier using UUID and MDC.
- Sanitized logs without passwords, tokens or unnecessary personal information.
- Production monitoring checklist.

## API Endpoints

| Method | Endpoint | Expected Status |
|---|---|---|
| GET | /api/students/grade?marks=85 | 200 OK |
| GET | /api/students/grade?marks=110 | 400 Bad Request |
| GET | /api/students/failure | 500 Internal Server Error |


## Result

All three logging scenarios were verified successfully. The sanitized log extract contains nine log entries with three unique request identifiers and no sensitive information.