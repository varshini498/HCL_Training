# College Registration – ER Diagram

## Third Normal Form (3NF)

```text
+------------------------+
|        FACULTY         |
+------------------------+
| FacultyID (PK)         |
| FacultyName            |
+------------------------+
            |
            | 1
         teaches
            | N
            |
+------------------------+       +------------------------+
|         COURSE         |       |        STUDENT         |
+------------------------+       +------------------------+
| CourseID (PK)          |       | StudentID (PK)         |
| CourseName             |       | StudentName            |
| FacultyID (FK)         |       | Department             |
| CourseFee              |       +------------------------+
+------------------------+                   |
            |                                |
            | 1                              | 1
         contains                         registers
            | N                              | N
            |                                |
            +----------+          +----------+
                       |          |
                +------------------------+
                |      REGISTRATION      |
                +------------------------+
                | StudentID (PK, FK)     |
                | CourseID  (PK, FK)     |
                +------------------------+
```

## Relationships and Cardinalities

| Entities | Cardinality |
|---|---|
| Faculty - Course | 1:N |
| Student - Registration | 1:N |
| Course - Registration | 1:N |
| Student - Course | M:N |

## Legend

- PK: Primary Key
- FK: Foreign Key
- 1: One
- N: Zero or More

Registration acts as a junction table between Student and Course.