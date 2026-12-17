# Day 29 - RESTful API Development (Part 2)

## Objective
Extend the Books REST API using advanced REST concepts.

## Concepts Covered
- Content negotiation (JSON and XML)
- PATCH for partial updates
- Nested resource endpoints
- API versioning
- RESTful HTTP methods

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/v1/books | Retrieve all books |
| GET | /api/v1/books/{id} | Retrieve a book |
| POST | /api/v1/books | Create a book |
| PUT | /api/v1/books/{id} | Update a book |
| PATCH | /api/v1/books/{id} | Partially update a book |
| DELETE | /api/v1/books/{id} | Delete a book |
| GET | /api/v1/authors/{id}/books | Retrieve books by author |

## Technologies Used
- Java 21
- Spring Boot
- Maven
- Postman

## Run the Application

```bash
mvn spring-boot:run
```

Base URL: http://localhost:8093/api/v1

## Testing
- PATCH functionality tested successfully.
- Screenshots are stored in the screenshots folder.
- XML response verification is pending.
- Postman collection is provided, but import verification is pending.