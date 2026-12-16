# Campus Placement & Internship Portal – Database

The project follows a database-per-service microservices architecture using MySQL.

## Databases

| Microservice | Database | Tables |
|---|---|---:|
| Auth Service | auth_db | 1 |
| Student Service | student_db | 4 |
| Placement Service | placement_db | 11 |

## Setup Order

1. auth/schema.sql
2. auth/seed.sql
3. student/schema.sql
4. student/seed.sql
5. student/indexes.sql
6. placement/schema.sql
7. placement/seed.sql
8. placement/indexes.sql
9. placement/views.sql

Seed and index scripts should be executed once during fresh database initialization.

## Architecture

- Each microservice owns its respective database.
- Cross-service references are maintained using external IDs.
- Inter-service communication is handled through REST APIs.
- Transactions and business validations are managed in the Spring Boot service layer.

## Database Configuration

- Database: MySQL
- Host: localhost
- Port: 3300

Database credentials are configured using environment variables.