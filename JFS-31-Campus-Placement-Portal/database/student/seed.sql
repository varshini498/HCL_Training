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