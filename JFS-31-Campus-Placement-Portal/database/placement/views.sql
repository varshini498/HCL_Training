USE placement_db;


-- 1. Drive Statistics

CREATE OR REPLACE VIEW vw_drive_statistics AS
SELECT
    d.drive_id,
    c.company_name,
    d.job_title,
    d.drive_type,
    d.status,

    COUNT(a.application_id) AS total_applications,

    SUM(
        CASE WHEN a.status = 'SELECTED'
        THEN 1 ELSE 0 END
    ) AS selected_students,

    SUM(
        CASE WHEN a.status = 'REJECTED'
        THEN 1 ELSE 0 END
    ) AS rejected_students,

    SUM(
        CASE WHEN o.status = 'ACCEPTED'
        THEN 1 ELSE 0 END
    ) AS accepted_offers

FROM placement_drives d

JOIN companies c
    ON d.company_id = c.company_id

LEFT JOIN applications a
    ON d.drive_id = a.drive_id

LEFT JOIN offers o
    ON a.application_id = o.application_id

GROUP BY
    d.drive_id,
    c.company_name,
    d.job_title,
    d.drive_type,
    d.status;



-- 2. Training Availability

CREATE OR REPLACE VIEW vw_training_availability AS
SELECT
    t.training_id,
    t.title,
    t.start_date,
    t.registration_deadline,
    t.capacity,
    t.status,

    COUNT(r.registration_id) AS registered_students,

    t.capacity - COUNT(r.registration_id)
        AS available_seats

FROM training_programs t

LEFT JOIN training_registrations r
    ON t.training_id = r.training_id

GROUP BY
    t.training_id,
    t.title,
    t.start_date,
    t.registration_deadline,
    t.capacity,
    t.status;



-- 3. Student Placement Status

CREATE OR REPLACE VIEW vw_placed_students AS
SELECT DISTINCT
    a.student_id

FROM offers o

JOIN applications a
    ON o.application_id = a.application_id

JOIN placement_drives d
    ON a.drive_id = d.drive_id

WHERE o.status = 'ACCEPTED'
AND d.drive_type = 'JOB';