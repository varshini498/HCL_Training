CREATE DATABASE IF NOT EXISTS course_enrollment_db;
USE course_enrollment_db;

CREATE TABLE IF NOT EXISTS Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    admission_date DATE NOT NULL,

    CONSTRAINT chk_student_id
        CHECK (student_id > 0)
);

CREATE TABLE IF NOT EXISTS Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_course_id
        CHECK (course_id > 0),

    CONSTRAINT chk_course_fee
        CHECK (course_fee >= 0)
);

CREATE TABLE IF NOT EXISTS Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CONSTRAINT chk_enrollment_id
        CHECK (enrollment_id > 0),

    CONSTRAINT chk_enrollment_status
        CHECK (
            status IN ('ACTIVE', 'COMPLETED', 'CANCELLED')
        ),

    CONSTRAINT uq_student_course
        UNIQUE (student_id, course_id)
);

CREATE TABLE IF NOT EXISTS Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_payment_enrollment
        FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CONSTRAINT chk_payment_id
        CHECK (payment_id > 0),

    CONSTRAINT chk_payment_amount
        CHECK (amount >= 0),

    CONSTRAINT chk_payment_status
        CHECK (
            payment_status IN (
                'SUCCESS', 'PENDING', 'FAILED'
            )
        )
);

SHOW TABLES;

DESCRIBE Student;
DESCRIBE Course;
DESCRIBE Enrollment;
DESCRIBE Payment;
