USE employee_management;

SELECT * FROM employees;

SELECT employee_id, employee_name, salary
FROM employees
WHERE salary > 50000;

SELECT employee_name, salary
FROM employees
WHERE salary BETWEEN 40000 AND 60000;

SELECT employee_id, employee_name
FROM employees
WHERE employee_name LIKE 'A%';

SELECT employee_name, department_id
FROM employees
WHERE department_id IN (1, 2, 3);

SELECT employee_name, manager_id
FROM employees
WHERE manager_id IS NULL;

SELECT employee_name, is_active
FROM employees
WHERE is_active = FALSE;

SELECT employee_name, hire_date
FROM employees
WHERE hire_date >= '2024-01-01';

SELECT employee_name, salary
FROM employees
ORDER BY salary DESC;

SELECT employee_name, salary
FROM employees
ORDER BY salary DESC, employee_id ASC
LIMIT 5;

SELECT employee_name, salary, department_id
FROM employees
WHERE department_id = 1
AND salary > 40000
AND is_active = TRUE;

SELECT employee_name, department_id, salary
FROM employees
ORDER BY department_id ASC, salary DESC;

INSERT INTO employees
(employee_id, employee_name, email, salary,
 hire_date, department_id, manager_id, is_active)
VALUES
(31, 'Varshini', 'varshini@example.com',
 45000, '2026-12-07', 1, 1, TRUE);

SELECT * FROM employees
WHERE employee_id = 31;

UPDATE employees
SET salary = 50000
WHERE employee_id = 31;


SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 31;

DELETE FROM employees
WHERE employee_id = 31;


SELECT * FROM employees
WHERE employee_id = 31;

START TRANSACTION;


SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 6;

UPDATE employees
SET salary = 55000
WHERE employee_id = 6;

SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 6;

ROLLBACK;

SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 6;

START TRANSACTION;

SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 7;

UPDATE employees
SET salary = 56000
WHERE employee_id = 7;

SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 7;

COMMIT;

SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 7;

START TRANSACTION;

SELECT * FROM employees
WHERE employee_id = 30;

DELETE FROM employees
WHERE employee_id = 30;

SELECT * FROM employees
WHERE employee_id = 30;

ROLLBACK;

SELECT * FROM employees
WHERE employee_id = 30;

SELECT COUNT(*) AS total_departments
FROM departments;

SELECT COUNT(*) AS total_employees
FROM employees;