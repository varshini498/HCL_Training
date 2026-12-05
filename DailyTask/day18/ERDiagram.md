+------------------------+
|        FACULTY         |
+------------------------+
| FacultyID (PK)         |
| FacultyName            |
+------------------------+
            |
            | 1
            |
         teaches
            |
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
            |                                |
         contains                         registers
            |                                |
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