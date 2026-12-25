# Day 37 – Authentication & Authorization

## Objective

Secure the Books REST API using Spring Security and role-based authorization.

## Tasks Completed

- Implemented database-backed authentication.
- Used BCrypt for password hashing.
- Configured USER and ADMIN roles.
- Implemented SecurityFilterChain and UserDetailsService.
- Configured URL-based and method-level authorization using @PreAuthorize.
- Implemented custom 401 and 403 JSON responses.
- Tested authentication and authorization using Postman.

## Result

The Books API is secured with role-based access control. USER can view books, while ADMIN can perform CRUD operations.