USE course_enrollment_db;

INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(101, 'Subiksha', 'AIML', 'subiksha@example.com', '2023-08-01'),
(102, 'Varshini', 'AIML', 'varshini@example.com', '2023-08-01'),
(103, 'Kalaimathi', 'AIML', 'kalaimathi@example.com', '2023-08-01'),
(104, 'Priya', 'AIML', 'priya@example.com', '2023-08-02'),
(105, 'Adharsh', 'CSE', 'adharsh@example.com', '2023-08-02'),
(106, 'Rahul', 'CSE', 'rahul@example.com', '2023-08-03'),
(107, 'Arun', 'CSE', 'arun@example.com', '2023-08-03'),
(108, 'Sneha', 'IT', 'sneha@example.com', '2023-08-04'),
(109, 'Ridhu', 'IT', 'ridhu@example.com', '2023-08-04'),
(110, 'Divya', 'IT', 'divya@example.com', '2023-08-05');

INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(201, 'Java Full Stack Development', 'Programming', 15000.00),
(202, 'Python Programming', 'Programming', 8000.00),
(203, 'Machine Learning', 'Artificial Intelligence', 18000.00),
(204, 'SQL and Database Management', 'Database', 5000.00),
(205, 'Cloud Computing', 'Cloud Technology', 25000.00);

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(301, 101, 201, '2026-10-01', 'COMPLETED'),
(302, 101, 203, '2026-10-02', 'ACTIVE'),
(303, 102, 201, '2026-10-02', 'ACTIVE'),
(304, 102, 204, '2026-10-03', 'COMPLETED'),
(305, 103, 203, '2026-10-03', 'ACTIVE'),
(306, 103, 202, '2026-10-04', 'COMPLETED'),
(307, 104, 204, '2026-10-04', 'ACTIVE'),
(308, 105, 201, '2026-10-05', 'COMPLETED'),
(309, 105, 205, '2026-10-05', 'ACTIVE'),
(310, 106, 201, '2026-10-06', 'ACTIVE'),
(311, 106, 202, '2026-10-06', 'ACTIVE'),
(312, 107, 204, '2026-10-07', 'CANCELLED'),
(313, 108, 201, '2026-10-07', 'COMPLETED'),
(314, 108, 203, '2026-10-08', 'ACTIVE'),
(315, 108, 202, '2026-10-08', 'ACTIVE');

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(401, 301, 15000.00, '2026-10-01', 'SUCCESS'),
(402, 302, 18000.00, '2026-10-02', 'SUCCESS'),
(403, 303, 15000.00, '2026-10-02', 'PENDING'),
(404, 304, 5000.00, '2026-10-03', 'SUCCESS'),
(405, 305, 18000.00, '2026-10-03', 'SUCCESS'),
(406, 306, 8000.00, '2026-10-04', 'SUCCESS'),
(407, 307, 5000.00, '2026-10-04', 'PENDING'),
(408, 308, 15000.00, '2026-10-05', 'SUCCESS'),
(409, 309, 25000.00, '2026-10-05', 'SUCCESS'),
(410, 310, 15000.00, '2026-10-06', 'FAILED'),
(411, 311, 8000.00, '2026-10-06', 'SUCCESS'),
(412, 312, 5000.00, '2026-10-07', 'FAILED'),
(413, 313, 15000.00, '2026-10-07', 'SUCCESS'),
(414, 314, 18000.00, '2026-10-08', 'PENDING'),
(415, 315, 8000.00, '2026-10-08', 'SUCCESS');

SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;

SELECT 'Student' AS table_name,
       COUNT(*) AS total_records
FROM Student

UNION ALL

SELECT 'Course', COUNT(*)
FROM Course

UNION ALL

SELECT 'Enrollment', COUNT(*)
FROM Enrollment

UNION ALL

SELECT 'Payment', COUNT(*)
FROM Payment;
