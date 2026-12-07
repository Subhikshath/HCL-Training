
USE employee_management;

-- Insert 5 departments
INSERT INTO departments (department_id, department_name)
VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance'),
(4, 'Marketing'),
(5, 'Sales');

-- Insert 30 employees
INSERT INTO employees
(employee_id, employee_name, salary, department_id)
VALUES
(101, 'Arun', 45000, 1),
(102, 'Bala', 35000, 2),
(103, 'Charan', 55000, 3),
(104, 'Deepak', 60000, 1),
(105, 'Anand', 48000, 4),
(106, 'Karthik', 52000, 5),
(107, 'Ajay', 30000, 1),
(108, 'Divya', 42000, 2),
(109, 'Priya', 65000, 3),
(110, 'Ravi', 70000, 1),
(111, 'Akhil', 38000, 4),
(112, 'Meena', 47000, 5),
(113, 'Sanjay', 58000, 1),
(114, 'Anitha', 33000, 2),
(115, 'Vijay', 62000, 3),
(116, 'Kumar', 40000, 4),
(117, 'Rahul', 75000, 1),
(118, 'Sneha', 36000, 2),
(119, 'Arunima', 49000, 5),
(120, 'Manoj', 54000, 3),
(121, 'Abinaya', 44000, 1),
(122, 'Gokul', 39000, 4),
(123, 'Harish', 68000, 5),
(124, 'Aarthi', 32000, 2),
(125, 'Prakash', 57000, 3),
(126, 'Naveen', 46000, 1),
(127, 'Anandhi', 51000, 4),
(128, 'Suresh', 63000, 5),
(129, 'Mohan', 41000, 2),
(130, 'Aakash', 80000, 1);

-- Verify inserted records
SELECT COUNT(*) AS total_departments FROM departments;
SELECT COUNT(*) AS total_employees FROM employees;
