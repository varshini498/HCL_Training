USE course_enrollment_db;

SELECT student_id, student_name, department, email
FROM Student
WHERE department = 'AIML'
ORDER BY student_id;

SELECT course_id, course_name, category, course_fee
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000
ORDER BY course_fee;

SELECT
    s.student_id,
    s.student_name,
    COUNT(DISTINCT e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(DISTINCT e.course_id) > 1
ORDER BY total_courses DESC, s.student_id;

SELECT
    s.student_id,
    s.student_name,
    s.department,
    c.course_name,
    e.enrollment_date,
    e.status
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
LEFT JOIN Course c
    ON e.course_id = c.course_id
ORDER BY s.student_id, e.enrollment_id;

SELECT
    s.student_id,
    s.student_name,
    s.department
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
WHERE e.enrollment_id IS NULL
ORDER BY s.student_id;

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY total_enrollments DESC, c.course_id;

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

SELECT
    COALESCE(SUM(amount), 0) AS total_revenue
FROM Payment
WHERE payment_status = 'SUCCESS';

SELECT
    c.course_id,
    c.course_name,
    COALESCE(SUM(p.amount), 0) AS course_revenue
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
    AND p.payment_status = 'SUCCESS'
GROUP BY c.course_id, c.course_name
ORDER BY course_revenue DESC;

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    c.course_fee,
    e.status AS enrollment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
WHERE e.status <> 'CANCELLED'
AND (
    SELECT COALESCE(SUM(p.amount), 0)
    FROM Payment p
    WHERE p.enrollment_id = e.enrollment_id
    AND p.payment_status = 'SUCCESS'
) < c.course_fee
ORDER BY s.student_id;

SELECT
    payment_status,
    COUNT(*) AS total_payments,
    SUM(amount) AS total_amount
FROM Payment
GROUP BY payment_status
ORDER BY payment_status;

SELECT
    s.department,
    COUNT(DISTINCT s.student_id) AS total_students,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.department
ORDER BY total_enrollments DESC;
