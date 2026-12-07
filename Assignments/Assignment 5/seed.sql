USE student_course_db;

INSERT INTO Student
(student_id, student_name, email, department, age)
VALUES
(101, 'Ridhu', 'ridhu@example.com', 'AIML', 20),
(102, 'Meena', 'meena@example.com', 'CSE', 21),
(103, 'Adharsh', 'adharsh@example.com', 'AIML', 20),
(104, 'Priya', 'priya@example.com', 'IT', 19),
(105, 'Arun', 'arun@example.com', 'CSE', 22),
(106, 'Divya', 'divya@example.com', 'AIML', 21),
(107, 'Karthik', 'karthik@example.com', 'ECE', 20),
(108, 'Anitha', 'anitha@example.com', 'IT', 19),
(109, 'Sneha', 'sneha@example.com', 'CSE', 21),
(110, 'Varshini', 'varshini@example.com', 'AIML', 20);

INSERT INTO Course
(course_id, course_name, duration_months, course_fee)
VALUES
(201, 'Java Programming', 3, 5000),
(202, 'SQL and Database', 2, 4000),
(203, 'Python Programming', 3, 4500),
(204, 'Web Development', 4, 6000),
(205, 'Cloud Computing', 3, 7000);

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, marks)
VALUES
(1, 101, 201, '2026-12-01', 85),
(2, 101, 202, '2026-12-01', 92),
(3, 102, 201, '2026-12-01', 78),
(4, 102, 203, '2026-12-02', 88),
(5, 103, 202, '2026-12-02', 95),
(6, 103, 203, '2026-12-02', 90),
(7, 103, 204, '2026-12-03', 82),
(8, 104, 201, '2026-12-03', 65),
(9, 104, 204, '2026-12-03', 72),
(10, 105, 201, '2026-12-04', 58),
(11, 105, 202, '2026-12-04', 70),
(12, 106, 202, '2026-12-04', 88),
(13, 106, 203, '2026-12-05', 84),
(14, 107, 203, '2026-12-05', 76),
(15, 107, 204, '2026-12-05', 68),
(16, 108, 201, '2026-12-06', 91),
(17, 108, 202, '2026-12-06', 85),
(18, 108, 204, '2026-12-06', NULL);

COMMIT;


SELECT * FROM Student;

SELECT * FROM Course;

SELECT * FROM Enrollment;


SELECT
    (SELECT COUNT(*) FROM Student) AS total_students,
    (SELECT COUNT(*) FROM Course) AS total_courses,
    (SELECT COUNT(*) FROM Enrollment) AS total_enrollments;