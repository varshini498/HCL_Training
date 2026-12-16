# JFS-31 – Campus Placement & Internship Portal

## Project Overview

A Java Full Stack application designed to manage campus placements, student eligibility, recruitment drives, interviews, placement offers and training activities through a centralized platform.

## Technology Stack

- **Backend:** Java 21, Spring Boot, Spring Data JPA
- **Database:** MySQL, Hibernate
- **Security:** Spring Security, JWT, BCrypt
- **API Documentation:** Swagger / OpenAPI
- **Tools:** Maven, Postman, IntelliJ IDEA, Git, GitHub
- **Frontend:** React (Planned)

## System Architecture

| Service | Port | Database | Status |
|---|---|---|---|
| Auth Service | 8081 | auth_db | Implemented |
| Student Service | 8082 | student_db | Pending |
| Placement Service | 8083 | placement_db | Pending |

**Layered Architecture:**

Client → Controller → Service → Repository → Database

## Auth Service Features

- JWT-based authentication and role-based access control.
- Secure password hashing using BCrypt.
- User retrieval, filtering and counting.
- Pagination and sorting.
- User name update and account deactivation.
- Input validation and global exception handling.
- Swagger API documentation.

## User Roles

- Placement Officer
- Company Recruiter
- Student
- Faculty Coordinator

## Database Design

The Auth Service contains two normalized tables:

- **roles:** Stores role information.
- **users:** Stores user details and references the roles table through a foreign key.

**Relationship:** One Role → Many Users

Implemented using `@OneToMany` and `@ManyToOne`.

## REST API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/v1/auth/login | Login |
| GET | /api/v1/auth/me | Current user |
| GET | /api/v1/users | All users |
| GET | /api/v1/users/{userId} | User details |
| GET | /api/v1/users/role/{role} | Filter by role |
| GET | /api/v1/users/active | Active users |
| GET | /api/v1/users/count/{role} | User count |
| GET | /api/v1/users/paged | Pagination |
| PUT | /api/v1/users/{userId} | Update user name |
| DELETE | /api/v1/users/{userId} | Deactivate user |

## Concepts Implemented

| Concept | Implementation |
|---|---|
| Database Normalization | 3NF database design |
| DTO Separation | Request and response DTOs |
| JPA Relationships | Many-to-One and One-to-Many |
| Dependency Injection | Constructor injection |
| OOP | Encapsulation, inheritance, abstraction, polymorphism |
| Swagger | OpenAPI documentation and JWT authorization |
| HTTP Methods | GET, POST, PUT, DELETE |
| REST Controllers | AuthController and UserController |
| Pagination | Pageable, PageRequest, Page and Sort |
| Documentation | GitHub README |

## Running the Application

Configure the environment variables `DB_USERNAME`, `DB_PASSWORD`, `JWT_SECRET`, `DEMO_PASSWORD` and `SPRING_PROFILES_ACTIVE=dev`.

Navigate to `backend/auth-service` and execute:

```bash
mvn clean compile
mvn spring-boot:run
```

**Swagger URL:** http://127.0.0.1:8081/swagger-ui/index.html

## Current Status

Authentication, authorization, pagination and account deactivation have been demonstrated. PUT and Swagger testing require final verification.

Student Service, Placement Service, frontend integration and immediate JWT revocation are pending.

## Developer

**Varshini M**

HCL Java Full Stack Development – JFS-31