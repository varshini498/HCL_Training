# School Library – REST API Design

## Objective

Design a RESTful API to manage books, members, loans and reservations.

## API Design Table

| Resource | Method | URL | Request | Response | Status Codes |
|---|---|---|---|---|---|
| Books | GET | /api/v1/books | None | All books | 200 |
| Books | GET | /api/v1/books/5 | None | Book details | 200, 404 |
| Books | POST | /api/v1/books | Book details | Created book | 201, 400, 409, 422 |
| Books | PUT | /api/v1/books/5 | Complete details | Updated book | 200, 404, 422 |
| Books | PATCH | /api/v1/books/5 | Partial details | Updated book | 200, 404, 422 |
| Books | DELETE | /api/v1/books/5 | None | No content | 204, 404, 409 |
| Members | GET | /api/v1/members | None | All members | 200 |
| Members | POST | /api/v1/members | Member details | Created member | 201, 400, 409 |
| Loans | POST | /api/v1/loans | Book ID, Member ID | Created loan | 201, 404, 409 |
| Loans | PATCH | /api/v1/loans/10 | Return status | Updated loan | 200, 404, 409 |
| Loans | GET | /api/v1/members/1/loans | None | Loan history | 200, 404 |
| Reservations | POST | /api/v1/reservations | Book ID, Member ID | Created reservation | 201, 404, 409 |

Protected endpoints may return 401 or 403. Unexpected server errors return 500.

## HTTP Methods

| Method | Purpose | Safe | Idempotent |
|---|---|---|---|
| GET | Retrieve | Yes | Yes |
| POST | Create | No | Not guaranteed |
| PUT | Replace | No | Yes |
| PATCH | Partial update | No | Depends |
| DELETE | Delete | No | Yes |

## REST Principles

- Resource naming: Use plural nouns instead of action verbs.
- Versioning: Use /api/v1.
- Nesting: Represent related resources using nested URLs.
- Statelessness: Each request contains the required information.
- HATEOAS: Provide links to related resources in responses.
- Status codes: Return appropriate HTTP status codes.

## Learning Outcome

Understood REST API design, HTTP methods, resource naming, status codes, idempotency and statelessness.