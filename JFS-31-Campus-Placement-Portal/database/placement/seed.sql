USE placement_db;

START TRANSACTION;


-- 1. Companies

INSERT INTO companies (
    company_id,
    recruiter_id,
    company_name,
    industry,
    website,
    location,
    description
)
VALUES
(1, 2, 'TCS', 'IT Services',
 'https://www.tcs.com', 'Chennai',
 'IT consulting and technology services'),

(2, 3, 'Infosys', 'IT Services',
 'https://www.infosys.com', 'Bengaluru',
 'Digital services and consulting'),

(3, 4, 'HCLTech', 'IT Services',
 'https://www.hcltech.com', 'Chennai',
 'Technology and engineering services');


-- 2. Placement Drives

INSERT INTO placement_drives (
    drive_id,
    company_id,
    created_by,
    job_title,
    job_description,
    drive_type,
    offer_category,
    annual_ctc,
    monthly_stipend,
    job_location,
    application_deadline,
    drive_date,
    status
)
VALUES
(1, 1, 1,
 'Software Developer',
 'Java and software development',
 'JOB', 'DREAM',
 700000, NULL, 'Chennai',
 '2027-01-10 23:59:59',
 '2027-01-15 09:00:00',
 'OPEN'),

(2, 2, 1,
 'Systems Engineer',
 'Software engineering and IT services',
 'JOB', 'REGULAR',
 450000, NULL, 'Bengaluru',
 '2027-01-15 23:59:59',
 '2027-01-20 09:00:00',
 'OPEN'),

(3, 3, 1,
 'Java Full Stack Intern',
 'Java, Spring Boot and React development',
 'INTERNSHIP', 'REGULAR',
 NULL, 15000, 'Chennai',
 '2027-01-20 23:59:59',
 '2027-01-25 09:00:00',
 'OPEN'),

(4, 1, 1,
 'Associate Software Engineer',
 'Entry-level software engineering',
 'JOB', 'REGULAR',
 375000, NULL, 'Coimbatore',
 '2026-11-15 23:59:59',
 '2026-11-20 09:00:00',
 'COMPLETED');


-- 3. Eligibility Criteria

INSERT INTO drive_eligibility (
    drive_id,
    minimum_cgpa,
    minimum_tenth_percentage,
    minimum_twelfth_percentage,
    maximum_backlogs,
    graduation_year
)
VALUES
(1, 7.50, 60, 60, 0, 2027),
(2, 7.00, 60, 60, 0, 2027),
(3, 6.50, 60, 60, 1, 2027),
(4, 7.00, 60, 60, 0, 2027);


-- 4. Eligible Departments

INSERT INTO eligible_departments (
    drive_id,
    department_id
)
VALUES
(1, 1),
(1, 2),
(1, 3),

(2, 1),
(2, 2),
(2, 4),

(3, 1),
(3, 2),
(3, 3),

(4, 1),
(4, 2),
(4, 3);


-- 5. Student Applications

INSERT INTO applications (
    application_id,
    student_id,
    drive_id,
    applied_at,
    status
)
VALUES
(1, 1, 1, '2026-12-10 10:00:00', 'APPLIED'),
(2, 2, 1, '2026-12-10 11:00:00', 'APPLIED'),
(3, 3, 2, '2026-12-11 09:00:00', 'APPLIED'),
(4, 5, 3, '2026-12-11 10:00:00', 'APPLIED'),
(5, 6, 3, '2026-12-12 09:00:00', 'APPLIED'),

(6, 1, 4, '2026-11-10 10:00:00', 'SELECTED'),
(7, 3, 4, '2026-11-10 11:00:00', 'SELECTED'),
(8, 4, 4, '2026-11-11 09:00:00', 'REJECTED');


-- 6. Interview Rounds

INSERT INTO interview_rounds (
    round_id,
    drive_id,
    round_name,
    round_number,
    scheduled_at,
    description
)
VALUES
(1, 4, 'Aptitude Test', 1,
 '2026-11-20 09:00:00',
 'Logical reasoning and aptitude'),

(2, 4, 'Technical Interview', 2,
 '2026-11-20 11:00:00',
 'Programming and technical knowledge'),

(3, 4, 'HR Interview', 3,
 '2026-11-20 15:00:00',
 'Communication and behavioral assessment'),

(4, 1, 'Online Assessment', 1,
 '2027-01-15 09:00:00',
 'Coding and aptitude assessment'),

(5, 1, 'Technical Interview', 2,
 '2027-01-15 12:00:00',
 'Technical problem solving'),

(6, 1, 'HR Interview', 3,
 '2027-01-15 15:00:00',
 'Final HR discussion');


-- 7. Interview Results

INSERT INTO interview_results (
    round_id,
    application_id,
    drive_id,
    score,
    result,
    feedback
)
VALUES
(1, 6, 4, 85, 'PASSED', 'Good aptitude skills'),
(2, 6, 4, 90, 'PASSED', 'Strong technical knowledge'),
(3, 6, 4, 88, 'PASSED', 'Good communication'),

(1, 7, 4, 92, 'PASSED', 'Excellent performance'),
(2, 7, 4, 95, 'PASSED', 'Excellent coding skills'),
(3, 7, 4, 91, 'PASSED', 'Confident communication'),

(1, 8, 4, 42, 'FAILED', 'Needs aptitude practice');


-- 8. Offers

INSERT INTO offers (
    offer_id,
    application_id,
    annual_ctc,
    monthly_stipend,
    offer_date,
    response_deadline,
    status
)
VALUES
(1, 6, 375000, NULL,
 '2026-11-22',
 '2026-12-01 23:59:59',
 'ACCEPTED'),

(2, 7, 375000, NULL,
 '2026-11-22',
 '2026-12-20 23:59:59',
 'PENDING');


-- 9. Training Programs

INSERT INTO training_programs (
    training_id,
    title,
    trainer_name,
    description,
    start_date,
    end_date,
    registration_deadline,
    capacity,
    status
)
VALUES
(1, 'Java Full Stack Training',
 'Technical Trainer',
 'Java, Spring Boot and web development',
 '2026-12-21 09:00:00',
 '2026-12-23 16:00:00',
 '2026-12-20 23:59:59',
 50, 'OPEN'),

(2, 'Aptitude and Logical Reasoning',
 'Aptitude Trainer',
 'Quantitative aptitude and reasoning',
 '2026-12-24 09:00:00',
 '2026-12-26 16:00:00',
 '2026-12-23 23:59:59',
 40, 'OPEN'),

(3, 'Communication and HR Interview',
 'Soft Skills Trainer',
 'Interview preparation and communication',
 '2026-11-01 09:00:00',
 '2026-11-03 16:00:00',
 '2026-10-31 23:59:59',
 30, 'COMPLETED');


-- 10. Training Registrations

INSERT INTO training_registrations (
    training_id,
    student_id,
    registered_at,
    attendance_status
)
VALUES
(1, 1, '2026-12-10 10:00:00', 'PENDING'),
(1, 2, '2026-12-10 11:00:00', 'PENDING'),
(1, 5, '2026-12-11 09:00:00', 'PENDING'),
(2, 6, '2026-12-12 10:00:00', 'PENDING'),

(3, 1, '2026-10-25 10:00:00', 'PRESENT'),
(3, 4, '2026-10-26 11:00:00', 'ABSENT');

COMMIT;