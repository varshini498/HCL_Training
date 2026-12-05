# Day 18 – Relational Database Concepts

## Problem Statement

Normalize the college_registrations dataset containing student, course, faculty and fee details into Third Normal Form (3NF).

## 1. Original Flat Table

| StudentID | StudentName | Department | CourseID | CourseName | FacultyID | FacultyName | CourseFee |
|---|---|---|---|---|---|---|---:|
| S101 | Ridhu | AIML | C01 | Java | F01 | Ravi | 5000 |
| S101 | Ridhu | AIML | C02 | SQL | F02 | Priya | 4000 |
| S102 | Meena | CSE | C01 | Java | F01 | Ravi | 5000 |
| S102 | Meena | CSE | C03 | Python | F01 | Ravi | 4500 |
| S103 | Adharsh | AIML | C02 | SQL | F02 | Priya | 4000 |
| S103 | Adharsh | AIML | C03 | Python | F01 | Ravi | 4500 |

### Problems in the Flat Table

- Data Redundancy: Student, course and faculty details are repeated.
- Insertion Anomaly: A new course cannot be added without a registration.
- Update Anomaly: Changing a faculty name requires updating multiple records.
- Deletion Anomaly: Deleting the last registration may remove course information.

## 2. First Normal Form (1NF)

### Rules

- Each cell must contain a single value.
- No repeating groups.
- Each row must be uniquely identifiable.

The original dataset already satisfies 1NF because all attributes contain atomic values.

Composite Primary Key: (StudentID, CourseID)

### Functional Dependencies

- StudentID → StudentName, Department
- CourseID → CourseName, FacultyID, CourseFee
- FacultyID → FacultyName

## 3. Second Normal Form (2NF)

### Rules

- Must satisfy 1NF.
- Remove partial dependencies.

Student details depend only on StudentID, and course details depend only on CourseID.

Therefore, the original table is divided into three tables.

### Student Table

| StudentID (PK) | StudentName | Department |
|---|---|---|
| S101 | Ridhu | AIML |
| S102 | Meena | CSE |
| S103 | Adharsh | AIML |

### Course Table

| CourseID (PK) | CourseName | FacultyID | FacultyName | CourseFee |
|---|---|---|---|---:|
| C01 | Java | F01 | Ravi | 5000 |
| C02 | SQL | F02 | Priya | 4000 |
| C03 | Python | F01 | Ravi | 4500 |

### Registration Table

| StudentID (PK, FK) | CourseID (PK, FK) |
|---|---|
| S101 | C01 |
| S101 | C02 |
| S102 | C01 |
| S102 | C03 |
| S103 | C02 |
| S103 | C03 |

Partial dependencies are removed. However, FacultyName still depends on FacultyID, creating a transitive dependency.

## 4. Third Normal Form (3NF)

### Rules

- Must satisfy 2NF.
- Remove transitive dependencies.

Transitive Dependency:

CourseID → FacultyID → FacultyName

To remove this dependency, faculty details are stored in a separate table.

### Student Table

| StudentID (PK) | StudentName | Department |
|---|---|---|
| S101 | Ridhu | AIML |
| S102 | Meena | CSE |
| S103 | Adharsh | AIML |

### Faculty Table

| FacultyID (PK) | FacultyName |
|---|---|
| F01 | Ravi |
| F02 | Priya |

### Course Table

| CourseID (PK) | CourseName | FacultyID (FK) | CourseFee |
|---|---|---|---:|
| C01 | Java | F01 | 5000 |
| C02 | SQL | F02 | 4000 |
| C03 | Python | F01 | 4500 |

### Registration Table

| StudentID (PK, FK) | CourseID (PK, FK) |
|---|---|
| S101 | C01 |
| S101 | C02 |
| S102 | C01 |
| S102 | C03 |
| S103 | C02 |
| S103 | C03 |

The final database satisfies 3NF because partial and transitive dependencies have been removed.

## 5. Key Justification

| Table | Primary Key | Foreign Key |
|---|---|---|
| Student | StudentID | None |
| Faculty | FacultyID | None |
| Course | CourseID | FacultyID |
| Registration | StudentID + CourseID | StudentID, CourseID |

- Primary Key: Uniquely identifies each record.
- Candidate Key: A minimal set of attributes that uniquely identifies a record.
- Foreign Key: Establishes relationships between tables.
- Composite Key: Uses multiple attributes to uniquely identify a record.

The Registration table uses StudentID and CourseID as a composite primary key to prevent duplicate registrations.

## 6. Relationships and Cardinalities

| Entities | Relationship |
|---|---|
| Faculty → Course | One-to-Many (1:N) |
| Student → Registration | One-to-Many (1:N) |
| Course → Registration | One-to-Many (1:N) |
| Student → Course | Many-to-Many (M:N) |

Registration acts as a junction table between Student and Course.

## 7. Design Assumptions

- Each course is assigned to one faculty member.
- Each course has a fixed fee.
- A faculty member can teach multiple courses.
- A student can register for multiple courses.
- Duplicate student-course registrations are not allowed.

## 8. RDBMS vs NoSQL

| RDBMS | NoSQL |
|---|---|
| Stores data in relational tables | Supports documents, key-value pairs and other data models |
| Typically uses a predefined schema | Often supports flexible schemas |
| Supports relationships using keys | Relationship handling depends on the database |
| Examples: MySQL, PostgreSQL | Examples: MongoDB, Redis |
| Suitable for structured registration and banking systems | Suitable for flexible content and large-scale applications |

RDBMS is suitable for the college registration system because it requires structured data, relationships and referential integrity.

## 9. Final Result

The original flat table is normalized into four tables:

- Student
- Faculty
- Course
- Registration

The final design satisfies 3NF under the stated business assumptions, reduces data redundancy and prevents common database anomalies.

## Learning Outcome

Learned relational database concepts, normalization from 1NF to 3NF, functional dependencies, database keys, relationships and cardinalities.