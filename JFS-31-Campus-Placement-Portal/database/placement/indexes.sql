USE placement_db;


-- Search available placement drives

CREATE INDEX idx_drive_status_deadline
ON placement_drives (
    status,
    application_deadline
);


-- Filter applications by drive and status

CREATE INDEX idx_application_drive_status
ON applications (
    drive_id,
    status
);


-- Retrieve student application history

CREATE INDEX idx_student_application_history
ON applications (
    student_id,
    applied_at
);


-- Filter interview results

CREATE INDEX idx_round_result
ON interview_results (
    round_id,
    result
);


-- Search offers by status and deadline

CREATE INDEX idx_offer_status_deadline
ON offers (
    status,
    response_deadline
);


-- Search available training programs

CREATE INDEX idx_training_status_deadline
ON training_programs (
    status,
    registration_deadline
);


-- Retrieve student training history

CREATE INDEX idx_student_training_history
ON training_registrations (
    student_id,
    registered_at
);