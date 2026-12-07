CREATE DATABASE IF NOT EXISTS student_course_db;

USE student_course_db;

CREATE TABLE IF NOT EXISTS Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    department VARCHAR(50) NOT NULL,
    age INT NOT NULL,

    CHECK (age >= 17)
);

CREATE TABLE IF NOT EXISTS Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL UNIQUE,
    duration_months INT NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CHECK (duration_months > 0),
    CHECK (course_fee >= 0)
);

CREATE TABLE IF NOT EXISTS Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    marks DECIMAL(5,2),

    CONSTRAINT fk_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CONSTRAINT unique_enrollment
        UNIQUE (student_id, course_id),

    CHECK (marks BETWEEN 0 AND 100)
);

SHOW TABLES;

DESCRIBE Student;

DESCRIBE Course;

DESCRIBE Enrollment;