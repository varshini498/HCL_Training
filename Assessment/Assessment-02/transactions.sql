USE course_enrollment_db;

SELECT COUNT(*) AS initial_enrollments
FROM Enrollment;

SELECT COUNT(*) AS initial_payments
FROM Payment;

START TRANSACTION;
INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(316, 109, 202, '2026-12-10', 'ACTIVE');

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(416, 316, 8000.00, '2026-12-10', 'SUCCESS');

COMMIT;

SELECT *
FROM Enrollment
WHERE enrollment_id = 316;

SELECT *
FROM Payment
WHERE payment_id = 416;


START TRANSACTION;

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, status)
VALUES
(317, 110, 203, '2026-12-10', 'ACTIVE');

INSERT INTO Payment
(payment_id, enrollment_id, amount, payment_date, payment_status)
VALUES
(417, 317, 18000.00, '2026-12-10', 'FAILED');

SELECT *
FROM Enrollment
WHERE enrollment_id = 317;

SELECT *
FROM Payment
WHERE payment_id = 417;

ROLLBACK;

SELECT *
FROM Enrollment
WHERE enrollment_id = 317;

SELECT *
FROM Payment
WHERE payment_id = 417;


SELECT COUNT(*) AS final_enrollments
FROM Enrollment;

SELECT COUNT(*) AS final_payments
FROM Payment;

SELECT SUM(amount) AS updated_total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';
