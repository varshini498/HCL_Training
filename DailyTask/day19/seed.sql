USE employee_management;


INSERT INTO departments
(department_id, department_name, location)
VALUES
(1, 'IT', 'Coimbatore'),
(2, 'HR', 'Chennai'),
(3, 'Finance', 'Bangalore'),
(4, 'Marketing', 'Hyderabad'),
(5, 'Operations', 'Madurai');


INSERT INTO employees
(employee_id, employee_name, email, salary,
 hire_date, department_id, manager_id, is_active)
VALUES
(1, 'Ridhu', 'ridhu@example.com', 85000, '2020-01-10', 1, NULL, TRUE),
(2, 'Meena', 'meena@example.com', 75000, '2020-03-15', 2, NULL, TRUE),
(3, 'Adharsh', 'adharsh@example.com', 80000, '2019-06-20', 3, NULL, TRUE),
(4, 'Priya', 'priya@example.com', 72000, '2021-02-12', 4, NULL, TRUE),
(5, 'Ravi', 'ravi@example.com', 70000, '2020-08-25', 5, NULL, TRUE);


INSERT INTO employees
(employee_id, employee_name, email, salary,
 hire_date, department_id, manager_id, is_active)
VALUES
(6, 'Arun', 'arun@example.com', 45000, '2023-01-10', 1, 1, TRUE),
(7, 'Anitha', 'anitha@example.com', 52000, '2022-04-15', 1, 1, TRUE),
(8, 'Divya', 'divya@example.com', 38000, '2024-02-20', 1, 1, TRUE),
(9, 'Karthik', 'karthik@example.com', 60000, '2022-07-12', 1, 1, TRUE),
(10, 'Sneha', 'sneha@example.com', 35000, '2025-01-05', 1, 1, FALSE),

(11, 'Akash', 'akash@example.com', 42000, '2023-03-18', 2, 2, TRUE),
(12, 'Nandhini', 'nandhini@example.com', 48000, '2022-06-22', 2, 2, TRUE),
(13, 'Vijay', 'vijay@example.com', 32000, '2024-05-10', 2, 2, TRUE),
(14, 'Keerthi', 'keerthi@example.com', 55000, '2021-09-14', 2, 2, TRUE),
(15, 'Harini', 'harini@example.com', 30000, '2025-02-11', 2, 2, FALSE),

(16, 'Ajay', 'ajay@example.com', 58000, '2022-01-17', 3, 3, TRUE),
(17, 'Swetha', 'swetha@example.com', 62000, '2021-04-21', 3, 3, TRUE),
(18, 'Manoj', 'manoj@example.com', 40000, '2023-08-16', 3, 3, TRUE),
(19, 'Deepika', 'deepika@example.com', 47000, '2023-11-12', 3, 3, TRUE),
(20, 'Sanjay', 'sanjay@example.com', 36000, '2024-06-19', 3, 3, FALSE),

(21, 'Aishwarya', 'aishwarya@example.com', 50000, '2022-03-09', 4, 4, TRUE),
(22, 'Rahul', 'rahul@example.com', 44000, '2023-05-13', 4, 4, TRUE),
(23, 'Pavithra', 'pavithra@example.com', 39000, '2024-01-24', 4, 4, TRUE),
(24, 'Surya', 'surya@example.com', 57000, '2021-12-08', 4, 4, TRUE),
(25, 'Janani', 'janani@example.com', 34000, '2025-03-15', 4, 4, FALSE),

(26, 'Ashwin', 'ashwin@example.com', 46000, '2023-02-18', 5, 5, TRUE),
(27, 'Kavya', 'kavya@example.com', 53000, '2022-08-25', 5, 5, TRUE),
(28, 'Prakash', 'prakash@example.com', 37000, '2024-04-11', 5, 5, TRUE),
(29, 'Varun', 'varun@example.com', 49000, '2023-07-20', 5, 5, TRUE),
(30, 'Lakshmi', 'lakshmi@example.com', 31000, '2025-05-10', 5, 5, FALSE);



SELECT * FROM departments;

SELECT * FROM employees;

SELECT COUNT(*) AS total_departments FROM departments;

SELECT COUNT(*) AS total_employees FROM employees;