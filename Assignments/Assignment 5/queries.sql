USE student_course_db;

SELECT student_id, student_name, department
FROM Student
WHERE department = 'AIML';

SELECT student_id, student_name, department
FROM Student
WHERE department IN ('AIML', 'CSE');

SELECT student_id, student_name, age
FROM Student
WHERE age BETWEEN 19 AND 20;

SELECT student_id, student_name
FROM Student
WHERE student_name LIKE 'A%';


SELECT course_name, course_fee
FROM Course
WHERE course_fee BETWEEN 4000 AND 5000;

SELECT student_id, course_id, marks
FROM Enrollment
WHERE marks > 80;

SELECT course_id, course_name
FROM Course
WHERE course_name LIKE '%Programming%';