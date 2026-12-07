
USE employee_management;

-- Q1. Display employees earning more than 40000.
SELECT *
FROM employees
WHERE salary > 40000;


-- Q2. Display employees whose salary is between 30000 and 60000.
SELECT *
FROM employees
WHERE salary BETWEEN 30000 AND 60000;


-- Q3. Display employees whose names start with 'A'.
SELECT *
FROM employees
WHERE employee_name LIKE 'A%';


-- Q4. Display employees belonging to IT and Finance departments.
SELECT *
FROM employees
WHERE department_id IN (1, 3);


-- Q5. Display employees whose names end with 'n'.
SELECT *
FROM employees
WHERE employee_name LIKE '%n';


-- Q6. Display employees earning less than 50000.
SELECT *
FROM employees
WHERE salary < 50000;


-- Q7. Display employees sorted by salary in ascending order.
SELECT *
FROM employees
ORDER BY salary ASC;


-- Q8. Display employees sorted by salary in descending order.
SELECT *
FROM employees
ORDER BY salary DESC;


-- Q9. Display the top 5 highest-paid employees.
SELECT *
FROM employees
ORDER BY salary DESC
LIMIT 5;


-- Q10. Display employees working in IT and Finance departments
-- along with their department names.
SELECT
    e.employee_id,
    e.employee_name,
    e.salary,
    d.department_name
FROM employees e
JOIN departments d
    ON e.department_id = d.department_id
WHERE d.department_name IN ('IT', 'Finance');


-- Q11. Display employees whose names contain the letter 'a'.
SELECT *
FROM employees
WHERE employee_name LIKE '%a%';


-- Q12. Display the total number of employees in each department.
SELECT
    d.department_name,
    COUNT(e.employee_id) AS total_employees
FROM departments d
LEFT JOIN employees e
    ON d.department_id = e.department_id
GROUP BY d.department_id, d.department_name
ORDER BY total_employees DESC;
