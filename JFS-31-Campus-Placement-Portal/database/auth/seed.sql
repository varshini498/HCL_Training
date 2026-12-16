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