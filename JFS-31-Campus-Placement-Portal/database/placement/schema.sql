CREATE DATABASE IF NOT EXISTS placement_db;

USE placement_db;


-- 1. Companies

CREATE TABLE IF NOT EXISTS companies (
    company_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    recruiter_id BIGINT,
    company_name VARCHAR(150) NOT NULL UNIQUE,
    industry VARCHAR(100),
    website VARCHAR(255),
    location VARCHAR(150),
    description TEXT
);


-- 2. Placement Drives

CREATE TABLE IF NOT EXISTS placement_drives (
    drive_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    company_id BIGINT NOT NULL,
    created_by BIGINT NOT NULL,

    job_title VARCHAR(150) NOT NULL,
    job_description TEXT,

    drive_type ENUM(
        'JOB',
        'INTERNSHIP'
    ) NOT NULL,

    offer_category ENUM(
        'REGULAR',
        'DREAM'
    ) NOT NULL DEFAULT 'REGULAR',

    annual_ctc DECIMAL(12,2),
    monthly_stipend DECIMAL(10,2),
    job_location VARCHAR(150),

    application_deadline DATETIME NOT NULL,
    drive_date DATETIME,

    status ENUM(
        'DRAFT',
        'OPEN',
        'CLOSED',
        'COMPLETED'
    ) NOT NULL DEFAULT 'DRAFT',

    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_drive_company
        FOREIGN KEY (company_id)
        REFERENCES companies(company_id),

    CONSTRAINT chk_drive_ctc
        CHECK (annual_ctc >= 0),

    CONSTRAINT chk_drive_stipend
        CHECK (monthly_stipend >= 0),

    CONSTRAINT chk_drive_date
        CHECK (drive_date >= application_deadline)
);


-- 3. Drive Eligibility

CREATE TABLE IF NOT EXISTS drive_eligibility (
    eligibility_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    drive_id BIGINT NOT NULL UNIQUE,

    minimum_cgpa DECIMAL(4,2) NOT NULL DEFAULT 0,

    minimum_tenth_percentage
        DECIMAL(5,2) NOT NULL DEFAULT 0,

    minimum_twelfth_percentage
        DECIMAL(5,2) NOT NULL DEFAULT 0,

    maximum_backlogs INT NOT NULL DEFAULT 0,
    graduation_year INT NOT NULL,

    CONSTRAINT fk_eligibility_drive
        FOREIGN KEY (drive_id)
        REFERENCES placement_drives(drive_id),

    CONSTRAINT chk_minimum_cgpa
        CHECK (minimum_cgpa BETWEEN 0 AND 10),

    CONSTRAINT chk_minimum_tenth
        CHECK (minimum_tenth_percentage BETWEEN 0 AND 100),

    CONSTRAINT chk_minimum_twelfth
        CHECK (minimum_twelfth_percentage BETWEEN 0 AND 100),

    CONSTRAINT chk_maximum_backlogs
        CHECK (maximum_backlogs >= 0)
);


-- 4. Eligible Departments

CREATE TABLE IF NOT EXISTS eligible_departments (
    drive_id BIGINT NOT NULL,
    department_id BIGINT NOT NULL,

    PRIMARY KEY (drive_id, department_id),

    CONSTRAINT fk_eligible_department_drive
        FOREIGN KEY (drive_id)
        REFERENCES placement_drives(drive_id)
);


-- 5. Applications

CREATE TABLE IF NOT EXISTS applications (
    application_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    drive_id BIGINT NOT NULL,

    applied_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    status ENUM(
        'APPLIED',
        'SHORTLISTED',
        'IN_PROGRESS',
        'SELECTED',
        'REJECTED',
        'WITHDRAWN'
    ) NOT NULL DEFAULT 'APPLIED',

    remarks VARCHAR(500),

    CONSTRAINT fk_application_drive
        FOREIGN KEY (drive_id)
        REFERENCES placement_drives(drive_id),

    CONSTRAINT uq_student_drive
        UNIQUE (student_id, drive_id),

    CONSTRAINT uq_application_drive
        UNIQUE (application_id, drive_id)
);


-- 6. Interview Rounds

CREATE TABLE IF NOT EXISTS interview_rounds (
    round_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    drive_id BIGINT NOT NULL,

    round_name VARCHAR(100) NOT NULL,
    round_number INT NOT NULL,
    scheduled_at DATETIME,
    description TEXT,

    CONSTRAINT fk_round_drive
        FOREIGN KEY (drive_id)
        REFERENCES placement_drives(drive_id),

    CONSTRAINT uq_drive_round
        UNIQUE (drive_id, round_number),

    CONSTRAINT uq_round_drive
        UNIQUE (round_id, drive_id),

    CONSTRAINT chk_round_number
        CHECK (round_number > 0)
);


-- 7. Interview Results

CREATE TABLE IF NOT EXISTS interview_results (
    result_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    round_id BIGINT NOT NULL,
    application_id BIGINT NOT NULL,
    drive_id BIGINT NOT NULL,

    score DECIMAL(5,2),

    result ENUM(
        'PENDING',
        'PASSED',
        'FAILED'
    ) NOT NULL DEFAULT 'PENDING',

    feedback TEXT,

    updated_at DATETIME
        DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_result_round
        FOREIGN KEY (round_id, drive_id)
        REFERENCES interview_rounds(round_id, drive_id),

    CONSTRAINT fk_result_application
        FOREIGN KEY (application_id, drive_id)
        REFERENCES applications(application_id, drive_id),

    CONSTRAINT uq_application_round
        UNIQUE (application_id, round_id),

    CONSTRAINT chk_interview_score
        CHECK (score BETWEEN 0 AND 100)
);


-- 8. Offers

CREATE TABLE IF NOT EXISTS offers (
    offer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    application_id BIGINT NOT NULL UNIQUE,

    annual_ctc DECIMAL(12,2),
    monthly_stipend DECIMAL(10,2),

    offer_date DATE NOT NULL,
    response_deadline DATETIME,
    offer_letter_url VARCHAR(500),

    status ENUM(
        'PENDING',
        'ACCEPTED',
        'REJECTED',
        'EXPIRED'
    ) NOT NULL DEFAULT 'PENDING',

    CONSTRAINT fk_offer_application
        FOREIGN KEY (application_id)
        REFERENCES applications(application_id),

    CONSTRAINT chk_offer_ctc
        CHECK (annual_ctc >= 0),

    CONSTRAINT chk_offer_stipend
        CHECK (monthly_stipend >= 0),

    CONSTRAINT chk_offer_compensation
        CHECK (
            annual_ctc IS NOT NULL
            OR monthly_stipend IS NOT NULL
        ),

    CONSTRAINT chk_offer_deadline
        CHECK (response_deadline >= offer_date)
);


-- 9. Training Programs

CREATE TABLE IF NOT EXISTS training_programs (
    training_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    title VARCHAR(150) NOT NULL,
    trainer_name VARCHAR(100),
    description TEXT,

    start_date DATETIME NOT NULL,
    end_date DATETIME NOT NULL,
    registration_deadline DATETIME NOT NULL,

    capacity INT NOT NULL,

    status ENUM(
        'OPEN',
        'CLOSED',
        'COMPLETED'
    ) NOT NULL DEFAULT 'OPEN',

    CONSTRAINT chk_training_capacity
        CHECK (capacity > 0),

    CONSTRAINT chk_training_dates
        CHECK (end_date > start_date),

    CONSTRAINT chk_registration_deadline
        CHECK (registration_deadline <= start_date)
);


-- 10. Training Registrations

CREATE TABLE IF NOT EXISTS training_registrations (
    registration_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    training_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,

    registered_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    attendance_status ENUM(
        'PENDING',
        'PRESENT',
        'ABSENT'
    ) NOT NULL DEFAULT 'PENDING',

    CONSTRAINT fk_registration_training
        FOREIGN KEY (training_id)
        REFERENCES training_programs(training_id),

    CONSTRAINT uq_training_student
        UNIQUE (training_id, student_id)
);

CREATE TABLE IF NOT EXISTS student_offer_locks (
    student_id BIGINT PRIMARY KEY
);