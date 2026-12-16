# Assignment 6 – Spring Core, Spring Boot and REST

## Objective

Develop a Spring Boot REST API for managing student records.

## Technologies Used

Java 21, Spring Boot, Spring Data JPA, H2 Database, Maven and Swagger.

## Architecture

Controller → Service → Repository → Database

- Controller: Handles HTTP requests.
- Service: Contains business logic.
- Repository: Performs database operations.
- Entity: Represents student records.
- DTO: Transfers and validates data.

## API Endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| POST | /api/students | Add student |
| PUT | /api/students/{id} | Update student |
| PATCH | /api/students/{id} | Partial update |
| DELETE | /api/students/{id} | Delete student |

## Validation and Error Handling

Bean Validation and @Valid are used for input validation. Centralized exception handling is implemented using @ControllerAdvice.

## Run the Application

`.\mvnw.cmd spring-boot:run`

## API Documentation

http://localhost:8080/swagger-ui/index.html

## Output

API testing screenshots are available in the screenshots folder.

## Learning Outcome

Learned Spring Boot, layered architecture, REST API development, CRUD operations, validation, exception handling and OpenAPI documentation.