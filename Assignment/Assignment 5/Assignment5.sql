
-- =====================================================
-- ASSIGNMENT 5: SQL AND DATABASE
-- Student, Course and Enrollment Management
-- MySQL 8.0+
-- =====================================================

-- 1. CREATE MAIN DATABASE
CREATE DATABASE IF NOT EXISTS assignment5_student_course_db;
USE assignment5_student_course_db;

-- 2. CREATE TABLES

CREATE TABLE IF NOT EXISTS Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    admission_date DATE NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CHECK (course_fee >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    final_score DECIMAL(5,2),
    status VARCHAR(20) NOT NULL DEFAULT 'ENROLLED',

    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CONSTRAINT chk_final_score
        CHECK (final_score IS NULL OR final_score BETWEEN 0 AND 100),

    CONSTRAINT chk_enrollment_status
        CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED'))
) ENGINE=InnoDB;


-- 3. INSERT AT LEAST 10 STUDENTS
INSERT INTO Student
(student_id, student_name, department, email, admission_date)
VALUES
(1, 'Arun Kumar', 'CSE', 'arun@example.com', '2025-06-10'),
(2, 'Bala Murugan', 'ECE', 'bala@example.com', '2025-06-11'),
(3, 'Charan Raj', 'IT', 'charan@example.com', '2025-06-12'),
(4, 'Divya Sri', 'CSE', 'divya@example.com', '2025-06-13'),
(5, 'Ezhil Selvan', 'MECH', 'ezhil@example.com', '2025-06-14'),
(6, 'Farah Ahmed', 'ECE', 'farah@example.com', '2025-06-15'),
(7, 'Gokul Raj', 'IT', 'gokul@example.com', '2025-06-16'),
(8, 'Harini Devi', 'CSE', 'harini@example.com', '2025-06-17'),
(9, 'Irfan Ali', 'MECH', 'irfan@example.com', '2025-06-18'),
(10, 'Janani M', 'IT', 'janani@example.com', '2025-06-19')
ON DUPLICATE KEY UPDATE
    student_name = VALUES(student_name),
    department = VALUES(department),
    email = VALUES(email),
    admission_date = VALUES(admission_date);


-- 4. INSERT AT LEAST 5 COURSES
INSERT INTO Course
(course_id, course_name, category, course_fee)
VALUES
(101, 'Java Programming', 'Programming', 12000),
(102, 'SQL and Database Design', 'Database', 8000),
(103, 'Web Development', 'Development', 15000),
(104, 'Python for Data Science', 'Data Science', 18000),
(105, 'Cloud Fundamentals', 'Cloud', 22000)
ON DUPLICATE KEY UPDATE
    course_name = VALUES(course_name),
    category = VALUES(category),
    course_fee = VALUES(course_fee);


-- 5. INSERT ENROLLMENT RECORDS
-- Student 10 intentionally has no enrollment for LEFT JOIN demonstration.

INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, final_score, status)
VALUES
(1001, 1, 101, '2026-01-05', 88, 'COMPLETED'),
(1002, 1, 102, '2026-01-07', 91, 'COMPLETED'),
(1003, 2, 101, '2026-01-08', 76, 'COMPLETED'),
(1004, 2, 103, '2026-01-09', 82, 'COMPLETED'),
(1005, 3, 104, '2026-01-10', 95, 'COMPLETED'),
(1006, 3, 102, '2026-01-11', 79, 'COMPLETED'),
(1007, 4, 103, '2026-01-12', 89, 'COMPLETED'),
(1008, 4, 101, '2026-01-13', 93, 'COMPLETED'),
(1009, 5, 105, '2026-01-14', 72, 'COMPLETED'),
(1010, 6, 104, '2026-01-15', 86, 'COMPLETED'),
(1011, 6, 103, '2026-01-16', 90, 'COMPLETED'),
(1012, 7, 102, '2026-01-17', 84, 'COMPLETED'),
(1013, 8, 101, '2026-01-18', 97, 'COMPLETED'),
(1014, 9, 105, '2026-01-19', 80, 'COMPLETED')
ON DUPLICATE KEY UPDATE
    student_id = VALUES(student_id),
    course_id = VALUES(course_id),
    enrollment_date = VALUES(enrollment_date),
    final_score = VALUES(final_score),
    status = VALUES(status);


-- 6. VERIFY INSERTED RECORDS
SELECT COUNT(*) AS total_students FROM Student;
SELECT COUNT(*) AS total_courses FROM Course;
SELECT COUNT(*) AS total_enrollments FROM Enrollment;


-- =====================================================
-- 7. SELECT QUERIES: WHERE, IN, BETWEEN AND LIKE
-- =====================================================

-- WHERE: Students belonging to CSE
SELECT *
FROM Student
WHERE department = 'CSE';

-- IN: Students belonging to CSE or IT
SELECT *
FROM Student
WHERE department IN ('CSE', 'IT');

-- BETWEEN: Courses with fees between 8000 and 18000
SELECT *
FROM Course
WHERE course_fee BETWEEN 8000 AND 18000;

-- LIKE: Students whose names start with 'A'
SELECT *
FROM Student
WHERE student_name LIKE 'A%';


-- =====================================================
-- 8. INNER JOIN
-- Display students who have enrolled in courses
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.final_score,
    e.status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;


-- =====================================================
-- 9. LEFT JOIN
-- Display all students, including those without enrollment
-- =====================================================

SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
LEFT JOIN Course c
    ON e.course_id = c.course_id
ORDER BY s.student_id;


-- =====================================================
-- 10. COURSE-WISE REPORT USING GROUP BY, HAVING,
--     COUNT AND AVG
-- =====================================================

SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments,
    ROUND(AVG(e.final_score), 2) AS average_score
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 2
ORDER BY total_enrollments DESC;


-- =====================================================
-- 11. TRANSACTION DEMONSTRATION IN A TEST DATABASE
-- =====================================================

CREATE DATABASE IF NOT EXISTS assignment5_transaction_test_db;
USE assignment5_transaction_test_db;

CREATE TABLE IF NOT EXISTS TransactionDemo (
    transaction_id INT PRIMARY KEY,
    description VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

-- Remove only our previous demonstration records,
-- so the script can be executed again safely.
DELETE FROM TransactionDemo
WHERE transaction_id IN (9001, 9002);


-- ROLLBACK DEMONSTRATION

START TRANSACTION;

INSERT INTO TransactionDemo
(transaction_id, description, amount)
VALUES
(9001, 'Rollback demonstration', 5000);

-- Record exists before rollback
SELECT * FROM TransactionDemo
WHERE transaction_id = 9001;

ROLLBACK;

-- No record should exist after rollback
SELECT * FROM TransactionDemo
WHERE transaction_id = 9001;


-- COMMIT DEMONSTRATION

START TRANSACTION;

INSERT INTO TransactionDemo
(transaction_id, description, amount)
VALUES
(9002, 'Commit demonstration', 10000);

COMMIT;

-- Record should exist after commit
SELECT * FROM TransactionDemo
WHERE transaction_id = 9002;


-- Final transaction verification
SELECT * FROM TransactionDemo;

-- =====================================================
-- END OF ASSIGNMENT 5
-- =====================================================
