# Day 30 - Validation and Error Handling

## Objective
Implement validation and global exception handling in the Books API.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- Postman

## Features
- DTO validation using @Valid
- Custom @ValidIsbn annotation
- Global exception handling using @RestControllerAdvice
- ProblemDetail responses with field errors
- HTTP status code mapping


## Testing
- Valid book creation
- Invalid book details
- Invalid ISBN
- Missing required fields
- PATCH request validation
- Book not found
