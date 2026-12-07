USE student_course_db;

-- Task 6: Transaction demonstration

SELECT course_id, course_name, course_fee
FROM Course
WHERE course_id = 201;

START TRANSACTION;

UPDATE Course
SET course_fee = 5500
WHERE course_id = 201;

COMMIT;

SELECT course_id, course_name, course_fee
FROM Course
WHERE course_id = 201;


SELECT enrollment_id, student_id, marks
FROM Enrollment
WHERE enrollment_id = 1;

START TRANSACTION;

UPDATE Enrollment
SET marks = 95
WHERE enrollment_id = 1;

SELECT enrollment_id, student_id, marks
FROM Enrollment
WHERE enrollment_id = 1;

ROLLBACK;

SELECT enrollment_id, student_id, marks
FROM Enrollment
WHERE enrollment_id = 1;


START TRANSACTION;

INSERT INTO Enrollment
(enrollment_id, student_id, course_id,
 enrollment_date, marks)
VALUES
(19, 109, 205, '2026-12-07', NULL);

SELECT *
FROM Enrollment
WHERE enrollment_id = 19;

SELECT COUNT(*) AS temporary_enrollments
FROM Enrollment;


ROLLBACK;

SELECT *
FROM Enrollment
WHERE enrollment_id = 19;


SELECT COUNT(*) AS final_enrollments
FROM Enrollment;


SELECT
    (SELECT COUNT(*) FROM Student)
        AS total_students,

    (SELECT COUNT(*) FROM Course)
        AS total_courses,

    (SELECT COUNT(*) FROM Enrollment)
        AS total_enrollments,

    (SELECT course_fee FROM Course
     WHERE course_id = 201)
        AS committed_course_fee,

    (SELECT marks FROM Enrollment
     WHERE enrollment_id = 1)
        AS restored_marks,

    (SELECT COUNT(*) FROM Enrollment
     WHERE enrollment_id = 19)
        AS temporary_record_exists;