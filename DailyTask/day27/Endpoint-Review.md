# REST API Design Review

## Incorrect and Correct REST Endpoints

| No. | Incorrect Endpoint | Correct Endpoint | Reason |
|---|---|---|---|
| 1 | GET /deleteBook?id=5 | DELETE /api/v1/books/5 | Use DELETE for deletion. |
| 2 | GET /getAllBooks | GET /api/v1/books | Avoid action verbs in URLs. |
| 3 | POST /addBook | POST /api/v1/books | Use POST to create resources. |
| 4 | POST /updateBook/5 | PUT /api/v1/books/5 | Use PUT for complete updates. |
| 5 | GET /book/5 | GET /api/v1/books/5 | Use plural resource names and versioning. |
| 6 | GET /getMemberLoans?id=1 | GET /api/v1/members/1/loans | Use nested resources. |
| 7 | POST /changeBookTitle/5 | PATCH /api/v1/books/5 | Use PATCH for partial updates. |
| 8 | GET /createMember | POST /api/v1/members | GET must not create resources. |
| 9 | POST /searchBooks | GET /api/v1/books?title=Java | Use GET for simple search operations. |
| 10 | GET /cancelReservation/3 | DELETE /api/v1/reservations/3 | Use DELETE to remove a reservation. |

## Conclusion

REST APIs should use meaningful resource names, appropriate HTTP methods, versioning and standard status codes while maintaining statelessness and idempotency where applicable.