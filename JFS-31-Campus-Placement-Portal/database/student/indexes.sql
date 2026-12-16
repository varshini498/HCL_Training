USE student_db;

CREATE INDEX idx_academic_eligibility
ON academic_records (
    graduation_year,
    active_backlogs,
    cgpa
);