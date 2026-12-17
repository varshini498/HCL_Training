USE student_db;

START TRANSACTION;

-- 1. Department Records

INSERT INTO departments (
    department_id,
    department_name,
    department_code
)
VALUES
(1, 'Artificial Intelligence and Machine Learning', 'AIML'),
(2, 'Computer Science and Engineering', 'CSE'),
(3, 'Information Technology', 'IT'),
(4, 'Electronics and Communication Engineering', 'ECE'),
(5, 'Electrical and Electronics Engineering', 'EEE'),
(6, 'Mechanical Engineering', 'MECH');


-- 2. Student Profiles

INSERT INTO students (
    student_id,
    user_id,
    register_number,
    department_id
)
VALUES
(1, 5, 'STU001', 1),
(2, 6, 'STU002', 1),
(3, 7, 'STU003', 2),
(4, 8, 'STU004', 2),
(5, 9, 'STU005', 3),
(6, 10, 'STU006', 3),
(7, 11, 'STU007', 4),
(8, 12, 'STU008', 5),
(9, 13, 'STU009', 1),
(10, 14, 'STU010', 6);


-- 3. Academic Records

INSERT INTO academic_records (
    academic_id,
    student_id,
    graduation_year,
    cgpa,
    tenth_percentage,
    twelfth_percentage,
    active_backlogs
)
VALUES
(1, 1, 2027, 8.50, 95.00, 92.00, 0),
(2, 2, 2027, 8.20, 90.00, 88.00, 0),
(3, 3, 2027, 9.10, 96.00, 94.00, 0),
(4, 4, 2027, 7.50, 85.00, 82.00, 0),
(5, 5, 2027, 8.80, 92.00, 90.00, 0),
(6, 6, 2027, 6.80, 78.00, 75.00, 1),
(7, 7, 2027, 7.90, 88.00, 85.00, 0),
(8, 8, 2027, 6.20, 70.00, 68.00, 2),
(9, 9, 2027, 9.30, 98.00, 96.00, 0),
(10, 10, 2027, 7.20, 80.00, 78.00, 0);

COMMIT;

-- Generate additional student profiles

USE student_db;

INSERT INTO students
    (user_id, register_number, department_id, skills)
SELECT
    u.user_id,
    CONCAT('DEMO2027', LPAD(u.user_id, 6, '0')),
    MOD(u.user_id - 1, 6) + 1,
    CASE MOD(u.user_id, 5)
        WHEN 0 THEN 'Java, SQL, Spring Boot'
        WHEN 1 THEN 'Python, Machine Learning'
        WHEN 2 THEN 'HTML, CSS, JavaScript'
        WHEN 3 THEN 'C, Java, Data Structures'
        ELSE 'Python, SQL, Data Analytics'
    END
FROM auth_db.users u
JOIN auth_db.roles r ON u.role_id = r.role_id
WHERE r.role_name = 'STUDENT'
AND NOT EXISTS (
    SELECT 1 FROM students s
    WHERE s.user_id = u.user_id
);

-- Generate academic records

INSERT INTO academic_records
(
    student_id,
    graduation_year,
    cgpa,
    tenth_percentage,
    twelfth_percentage,
    active_backlogs
)
SELECT
    s.student_id,
    2027 + MOD(s.student_id, 2),
    ROUND(6.00 + MOD(s.student_id * 17, 391) / 100, 2),
    ROUND(70 + MOD(s.student_id * 13, 3001) / 100, 2),
    ROUND(65 + MOD(s.student_id * 19, 3501) / 100, 2),
    CASE
        WHEN MOD(s.student_id, 10) = 0 THEN 2
        WHEN MOD(s.student_id, 5) = 0 THEN 1
        ELSE 0
    END
FROM students s
WHERE NOT EXISTS (
    SELECT 1 FROM academic_records a
    WHERE a.student_id = s.student_id
);

-- Populate synthetic contact details

UPDATE students
SET phone = CONCAT('DEMO', LPAD(student_id, 6, '0'))
WHERE register_number LIKE 'DEMO2027%'
AND phone IS NULL;