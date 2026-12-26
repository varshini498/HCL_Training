# Day 38 – JWT Authentication

## Objective

Implement stateless JWT authentication for the Books REST API using Spring Security.

## Implementation

- JWT header, payload and signature.
- Database-backed login authentication.
- Access token validity of 5 minutes.
- Refresh token validity of 24 hours.
- JWT validation using OncePerRequestFilter.
- Refresh token rotation.
- Logout using an in-memory token revocation list.
- Role-based authorization for USER and ADMIN.

## Authentication Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /auth/login | Generate tokens |
| POST | /auth/refresh | Refresh tokens |
| POST | /auth/logout | Revoke tokens |

## Expected Test Results

| Test | Expected Status |
|---|---|
| Login | 200 OK |
| Protected endpoint | 200 OK |
| Tampered token | 401 Unauthorized |
| Expired token | 401 Unauthorized |
| Refresh token | 200 OK |
| Logout | 204 No Content |
| Revoked token | 401 Unauthorized |
