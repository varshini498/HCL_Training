USE ai_validation_db;
SELECT
    d.department_name,
    COUNT(e.employee_id) AS employee_count
FROM departments AS d
LEFT JOIN employees AS e
    ON e.department_id = d.department_id
GROUP BY d.department_id, d.department_name
ORDER BY d.department_id ASC;

SELECT
    d.department_name,
    COUNT(e.employee_id) AS active_employee_count,
    COALESCE(SUM(e.salary), 0) AS total_active_salary,
    COALESCE(ROUND(AVG(e.salary), 2), 0.00) AS average_active_salary,
    COALESCE(MAX(e.salary), 0) AS maximum_active_salary,
    COALESCE(MIN(e.salary), 0) AS minimum_active_salary
FROM departments AS d
LEFT JOIN employees AS e
    ON e.department_id = d.department_id
   AND e.active = TRUE
GROUP BY d.department_id, d.department_name
ORDER BY d.department_id ASC;

SELECT
    d.department_name,
    COUNT(e.employee_id) AS active_employee_count,
    ROUND(AVG(e.salary), 2) AS average_active_salary
FROM departments AS d
JOIN employees AS e
    ON e.department_id = d.department_id
WHERE e.active = TRUE
GROUP BY d.department_id, d.department_name
HAVING AVG(e.salary) > 50000
ORDER BY AVG(e.salary) DESC;