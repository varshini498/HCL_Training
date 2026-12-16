CREATE DATABASE IF NOT EXISTS student_db;

USE student_db;

-- 1. Departments Table

CREATE TABLE IF NOT EXISTS departments (
    department_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    department_name VARCHAR(100) NOT NULL UNIQUE,

    department_code VARCHAR(20) NOT NULL UNIQUE
);


-- 2. Students Table

CREATE TABLE IF NOT EXISTS students (
    student_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL UNIQUE,

    register_number VARCHAR(30) NOT NULL UNIQUE,

    department_id BIGINT NOT NULL,

    phone VARCHAR(15),

    resume_url VARCHAR(500),

    skills TEXT,

    CONSTRAINT fk_student_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);


-- 3. Academic Records Table

CREATE TABLE IF NOT EXISTS academic_records (
    academic_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    student_id BIGINT NOT NULL UNIQUE,

    graduation_year INT NOT NULL,

    cgpa DECIMAL(4,2) NOT NULL,

    tenth_percentage DECIMAL(5,2) NOT NULL,

    twelfth_percentage DECIMAL(5,2),

    active_backlogs INT NOT NULL DEFAULT 0,

    CONSTRAINT fk_academic_student
        FOREIGN KEY (student_id)
        REFERENCES students(student_id),

    CONSTRAINT chk_cgpa
        CHECK (cgpa BETWEEN 0 AND 10),

    CONSTRAINT chk_tenth_percentage
        CHECK (tenth_percentage BETWEEN 0 AND 100),

    CONSTRAINT chk_twelfth_percentage
        CHECK (twelfth_percentage BETWEEN 0 AND 100),

    CONSTRAINT chk_active_backlogs
        CHECK (active_backlogs >= 0),

    CONSTRAINT chk_graduation_year
        CHECK (graduation_year >= 2000)
);
CREATE TABLE IF NOT EXISTS faculty_coordinators (
    coordinator_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    department_id BIGINT NOT NULL,

    CONSTRAINT uq_faculty_department
        UNIQUE (user_id, department_id),

    CONSTRAINT fk_faculty_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);