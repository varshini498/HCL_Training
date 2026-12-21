# Day 32 – Spring Data JPA

## Objective
Connect the Books REST API to MySQL using Spring Data JPA and Flyway.

## Concepts Implemented
- JPA entities and column mapping.
- JpaRepository and CRUD operations.
- Derived query methods.
- Custom JPQL query using @Query.
- Flyway schema migration.
- Data persistence using MySQL.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Flyway
- Maven
- Swagger

## Database Configuration
- Database: books_db
- Port: 3300

## Run the Application
Configure the DB_USERNAME and DB_PASSWORD environment variables.

`mvn spring-boot:run`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/books | Create book |
| GET | /api/v1/books | Retrieve all books |
| GET | /api/v1/books/{id} | Retrieve book by ID |
| PUT | /api/v1/books/{id} | Update book |
| PATCH | /api/v1/books/{id} | Partially update book |
| DELETE | /api/v1/books/{id} | Delete book |
| GET | /api/v1/books/search?author=jam | Derived query |
| GET | /api/v1/authors/1/books | Custom JPQL query |

## Swagger UI
http://localhost:8080/swagger-ui/index.html

## Expected Result
Book records are stored in MySQL and remain available after restarting the application.