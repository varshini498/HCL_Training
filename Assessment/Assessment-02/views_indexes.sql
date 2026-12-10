USE course_enrollment_db;
CREATE OR REPLACE VIEW StudentEnrollmentView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;


SELECT *
FROM StudentEnrollmentView;

SHOW CREATE VIEW StudentEnrollmentView;

EXPLAIN
SELECT *
FROM Enrollment
WHERE student_id = 101
ORDER BY enrollment_date;

CREATE INDEX idx_student_enrollment
ON Enrollment(student_id, enrollment_date);

SHOW INDEX FROM Enrollment;

EXPLAIN
SELECT *
FROM Enrollment
WHERE student_id = 101
ORDER BY enrollment_date;

SELECT *
FROM Enrollment
WHERE student_id = 101
ORDER BY enrollment_date;
