
USE employee_management;

-- =========================================
-- EXAMPLE 1: UPDATE AND ROLLBACK
-- =========================================

-- Check the original salary
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 101;

-- Start transaction
START TRANSACTION;

-- Update Arun's salary
UPDATE employees
SET salary = 50000
WHERE employee_id = 101;

-- Check the updated salary
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 101;

-- Undo the update
ROLLBACK;

-- Check whether the original salary is restored
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 101;


-- =========================================
-- EXAMPLE 2: UPDATE AND COMMIT
-- =========================================

-- Check Bala's original salary
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 102;

START TRANSACTION;

-- Update Bala's salary
UPDATE employees
SET salary = 36000
WHERE employee_id = 102;

-- Verify the updated salary
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 102;

-- Permanently save the update
COMMIT;

-- Verify the committed salary
SELECT employee_id, employee_name, salary
FROM employees
WHERE employee_id = 102;
