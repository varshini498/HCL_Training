USE ai_validation_db;
SELECT 'TEST 1: Original dataset' AS test_name;

SELECT
    IF(COUNT(*) = 4, 'PASS', 'FAIL')
    AS department_count_test
FROM departments;

SELECT
    IF(COUNT(*) = 10, 'PASS', 'FAIL')
    AS employee_count_test
FROM employees;

SELECT
    IF(COUNT(*) = 7, 'PASS', 'FAIL')
    AS active_employee_test
FROM employees
WHERE active = TRUE;

SELECT
    IF(COUNT(*) = 3, 'PASS', 'FAIL')
    AS inactive_employee_test
FROM employees
WHERE active = FALSE;

SELECT
    IF(SUM(salary) = 430000, 'PASS', 'FAIL')
    AS active_salary_test
FROM employees
WHERE active = TRUE;


SELECT 'TEST 2: Additional test data' AS test_name;

START TRANSACTION;

INSERT INTO departments
(department_id, department_name)
VALUES
(5, 'Operations'),
(6, 'Support'),
(7, 'Research');

INSERT INTO employees
(employee_id, employee_name, department_id, salary, active)
VALUES
(201, 'Test Employee A', 5, 70000, FALSE),
(202, 'Test Employee B', 6, 40000, TRUE),
(203, 'Test Employee C', 6, 80000, TRUE),
(204, 'Test Employee D', 7, 50000, TRUE);

SELECT
    IF(COUNT(*) = 7, 'PASS', 'FAIL')
    AS temporary_department_test
FROM departments;

SELECT
    IF(COUNT(*) = 14, 'PASS', 'FAIL')
    AS temporary_employee_test
FROM employees;

source C:/Users/dhana/Downloads/HCL_Training/DailyTask/day23/sql/ai_original.sql

ROLLBACK;

SELECT 'TEST 3: Rollback verification' AS test_name;

SELECT
    IF(COUNT(*) = 4, 'PASS', 'FAIL')
    AS restored_department_test
FROM departments;

SELECT
    IF(COUNT(*) = 10, 'PASS', 'FAIL')
    AS restored_employee_test
FROM employees;

SELECT
    IF(COUNT(*) = 0, 'PASS', 'FAIL')
    AS temporary_employees_removed
FROM employees
WHERE employee_id BETWEEN 201 AND 204;

SELECT
    IF(SUM(salary) = 430000, 'PASS', 'FAIL')
    AS restored_active_salary_test
FROM employees
WHERE active = TRUE;

SELECT 'SQL validation completed' AS message;