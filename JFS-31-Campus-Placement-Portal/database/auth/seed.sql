USE auth_db;

-- Insert roles
INSERT INTO roles (role_id, role_name, description)
VALUES
(1, 'PLACEMENT_OFFICER', 'Manages placement activities'),
(2, 'RECRUITER', 'Manages company recruitment'),
(3, 'STUDENT', 'Applies for placement opportunities'),
(4, 'FACULTY_COORDINATOR', 'Coordinates department placement activities');

-- Insert users
INSERT INTO users
(user_id, full_name, email, password_hash, role_id, is_active)
VALUES
(1, 'Placement Officer', 'officer@example.com',
'SEED_LOGIN_DISABLED', 1, FALSE),

(2, 'TCS Recruiter', 'tcs@example.com',
'SEED_LOGIN_DISABLED', 2, FALSE),

(3, 'Infosys Recruiter', 'infosys@example.com',
'SEED_LOGIN_DISABLED', 2, FALSE),

(4, 'HCL Recruiter', 'hcl@example.com',
'SEED_LOGIN_DISABLED', 2, FALSE),

(5, 'Subiksha', 'subiksha@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(6, 'Varshini', 'varshini@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(7, 'Kalaimathi', 'kalaimathi@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(8, 'Ridhu', 'ridhu@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(9, 'Adharsh', 'adharsh@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(10, 'Meena', 'meena@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(11, 'Priya', 'priya@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(12, 'Arun', 'arun@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(13, 'Divya', 'divya@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(14, 'Karthik', 'karthik@example.com',
'SEED_LOGIN_DISABLED', 3, FALSE),

(15, 'Faculty Coordinator', 'faculty@example.com',
'SEED_LOGIN_DISABLED', 4, FALSE);

-- Generate additional 90 student demo accounts

USE auth_db;

INSERT INTO users
    (full_name, email, password_hash, role_id, is_active)
WITH RECURSIVE numbers AS (
    SELECT 11 AS n
    UNION ALL
    SELECT n + 1 FROM numbers WHERE n < 100
)
SELECT
    CONCAT('Student ', n),
    CONCAT('student', n, '@example.com'),
    'SEED_LOGIN_DISABLED',
    (SELECT role_id FROM roles WHERE role_name = 'STUDENT'),
    FALSE
FROM numbers
WHERE NOT EXISTS (
    SELECT 1 FROM users
    WHERE email = CONCAT('student', numbers.n, '@example.com')
);
-- Assign realistic synthetic student names

UPDATE users
SET full_name = CONCAT(
    ELT(
        MOD(user_id - 16, 15) + 1,
        'Arjun', 'Kavya', 'Rahul', 'Priya',
        'Sanjay', 'Divya', 'Vikram', 'Ananya',
        'Karthik', 'Meena', 'Harish', 'Nandhini',
        'Pranav', 'Swetha', 'Akash'
    ),
    ' ',
    ELT(
        MOD(FLOOR((user_id - 16) / 15), 6) + 1,
        'Kumar', 'Raj', 'Selvan',
        'Krishnan', 'Raman', 'Murugan'
    )
)
WHERE user_id >= 16
AND email REGEXP '^student[0-9]+@example[.]com$'
AND password_hash = 'SEED_LOGIN_DISABLED';