# Day 34 – AI Integration (Spring Boot)

## AI Tool Used

GitHub Copilot

## Task

Generate a Product CRUD REST API using Spring Boot and review the generated code.

## AI Review Log

| No. | Issue Identified | Correction |
|---|---|---|
| 1 | Missing pagination | Added Pageable and Page. |
| 2 | Missing name length validation | Added @Size(max = 100). |
| 3 | Missing description length validation | Added @Size(max = 255). |
| 4 | Missing Location header | Added resource URI to the POST response. |
| 5 | ID exposed in request DTO | Created separate request and response DTOs. |
| 6 | Missing path ID validation | Added @Positive. |

## Result

Six issues were identified and corrected. The revised code improves REST API design, input validation and pagination.