# Day 28 – RESTful API Development

## Objective

Develop a RESTful Books API using Spring Boot to perform CRUD operations, search, input validation and exception handling.

## Technologies Used

- Java 21
- Spring Boot
- Maven
- Postman
- REST API

## Features

- Create a new book
- Retrieve all books
- Retrieve a book by ID
- Search books by title
- Update existing book details
- Delete a book
- Input validation and error handling
- DTO-based request and response handling

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/books | Create a book |
| GET | /api/v1/books | Retrieve all books |
| GET | /api/v1/books/{id} | Retrieve a book by ID |
| GET | /api/v1/books?title=Java | Search books |
| PUT | /api/v1/books/{id} | Update a book |
| DELETE | /api/v1/books/{id} | Delete a book |

## HTTP Status Codes

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

## How to Run

Navigate to the books-api directory and execute:

`mvn spring-boot:run`

Base URL: http://127.0.0.1:8093/api/v1/books

## API Testing

Postman is used to test CRUD operations and error responses. CRUD screenshots are stored in the screenshots folder.

## Learning Outcomes

- RESTful API development
- Controller, Service and DTO architecture
- HTTP methods and status codes
- Path variables and request parameters
- Input validation and exception handling

## Conclusion

Implemented a RESTful Books API using Spring Boot with in-memory storage. Data is reset whenever the application restarts.