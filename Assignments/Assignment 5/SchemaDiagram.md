# Student Course Enrollment - Schema Diagram

## ER Diagram

```text
+-----------------------+       +-----------------------+
|        Student        |       |         Course        |
+-----------------------+       +-----------------------+
| student_id (PK)       |       | course_id (PK)        |
| student_name          |       | course_name           |
| email (UNIQUE)        |       | duration_months       |
| department            |       | course_fee            |
| age                   |       +-----------------------+
+-----------------------+                  |
            |                              |
            | 1                            | 1
            |                              |
            | N                            | N
            +----------+      +------------+
                       |      |
              +-----------------------+
              |      Enrollment       |
              +-----------------------+
              | enrollment_id (PK)    |
              | student_id (FK)       |
              | course_id (FK)        |
              | enrollment_date       |
              | marks                 |
              +-----------------------+
```

## Relationships

- Student to Enrollment: One-to-Many
- Course to Enrollment: One-to-Many
- Student to Course: Many-to-Many through Enrollment

## Primary Keys

- Student: student_id
- Course: course_id
- Enrollment: enrollment_id

## Foreign Keys

- Enrollment.student_id references Student.student_id
- Enrollment.course_id references Course.course_id

## Constraints

- Primary keys uniquely identify records.
- Foreign keys maintain referential integrity.
- UNIQUE(student_id, course_id) prevents duplicate enrollments.
- CHECK constraints validate age, marks, duration and course fee.
- NULL marks indicate that an assessment is not yet completed.