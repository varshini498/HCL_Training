USE ai_validation_db;

INSERT INTO departments
(department_id, department_name)
VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance'),
(4, 'Marketing');

INSERT INTO employees
(employee_id, employee_name, department_id, salary, active)
VALUES
(101, 'Ridhu', 1, 60000, TRUE),
(102, 'Meena', 2, 40000, TRUE),
(103, 'Adharsh', 1, 75000, TRUE),
(104, 'Priya', 3, 55000, TRUE),
(105, 'Arun', 1, 45000, FALSE),
(106, 'Divya', 2, 50000, TRUE),
(107, 'Karthik', 3, 65000, FALSE),
(108, 'Sneha', 1, 80000, TRUE),
(109, 'Anitha', 2, 35000, FALSE),
(110, 'Varshini', 3, 70000, TRUE);

SELECT * FROM departments;

SELECT * FROM employees;

SELECT COUNT(*) AS total_departments
FROM departments;

SELECT COUNT(*) AS total_employees
FROM employees;

SELECT COUNT(*) AS active_employees
FROM employees
WHERE active = TRUE;

SELECT COUNT(*) AS inactive_employees
FROM employees
WHERE active = FALSE;