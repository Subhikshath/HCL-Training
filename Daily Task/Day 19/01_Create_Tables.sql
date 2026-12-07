
-- Day 19: Employee and Department Database

-- 1. Create the database
CREATE DATABASE IF NOT EXISTS employee_management;

-- 2. Select the database
USE employee_management;

-- 3. Create Departments table
CREATE TABLE IF NOT EXISTS departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL UNIQUE
);

-- 4. Create Employees table
CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL,
    department_id INT,

    CONSTRAINT fk_employee_department
        FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);

-- 5. Display the table structures
DESCRIBE departments;
DESCRIBE employees;
