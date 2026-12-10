
USE employee_management;

-- =========================================
-- DAY 21: DATABASE CONSTRAINTS
-- =========================================

-- 1. Add CHECK constraints

ALTER TABLE employees
ADD CONSTRAINT chk_employee_salary
CHECK (salary > 0);

ALTER TABLE employees
ADD CONSTRAINT chk_employee_name
CHECK (CHAR_LENGTH(TRIM(employee_name)) > 0);

ALTER TABLE departments
ADD CONSTRAINT chk_department_name
CHECK (CHAR_LENGTH(TRIM(department_name)) > 0);


-- 2. Create a composite index

CREATE INDEX idx_department_salary
ON employees(department_id, salary);


-- 3. Create a reporting view

CREATE VIEW employee_department_report AS
SELECT
    e.employee_id,
    e.employee_name,
    e.salary,
    d.department_name
FROM employees e
INNER JOIN departments d
    ON e.department_id = d.department_id;


-- 4. Test cascading deletes using separate test tables

CREATE TABLE cascade_test_departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE cascade_test_employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    department_id INT NOT NULL,

    CONSTRAINT fk_cascade_test_department
    FOREIGN KEY (department_id)
    REFERENCES cascade_test_departments(department_id)
    ON DELETE CASCADE
);

-- Insert test data

INSERT INTO cascade_test_departments
VALUES (900, 'Temporary Department');

INSERT INTO cascade_test_employees
VALUES (901, 'Temporary Employee', 900);

-- Check before deleting parent

SELECT * FROM cascade_test_departments;
SELECT * FROM cascade_test_employees;

-- Delete the parent department

DELETE FROM cascade_test_departments
WHERE department_id = 900;

-- The child employee should also be deleted

SELECT * FROM cascade_test_departments;
SELECT * FROM cascade_test_employees;

-- Clean up test tables

DROP TABLE cascade_test_employees;
DROP TABLE cascade_test_departments;
