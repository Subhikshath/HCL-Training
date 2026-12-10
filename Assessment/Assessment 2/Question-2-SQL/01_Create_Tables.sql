
CREATE DATABASE IF NOT EXISTS online_course_management;

USE online_course_management;

-- Drop existing tables if rerunning the script
DROP VIEW IF EXISTS student_course_payment_view;
DROP TABLE IF EXISTS payments;
DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS students;


-- 1. STUDENTS TABLE

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL,

    CHECK (CHAR_LENGTH(TRIM(student_name)) > 0),
    CHECK (CHAR_LENGTH(TRIM(department)) > 0)
);


-- 2. COURSES TABLE

CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CHECK (course_fee >= 0)
);


-- 3. ENROLLMENTS TABLE

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (student_id)
        REFERENCES students(student_id),

    FOREIGN KEY (course_id)
        REFERENCES courses(course_id),

    CHECK (status IN ('ENROLLED', 'COMPLETED', 'CANCELLED'))
);


-- 4. PAYMENTS TABLE

CREATE TABLE payments (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    FOREIGN KEY (enrollment_id)
        REFERENCES enrollments(enrollment_id),

    CHECK (amount >= 0),

    CHECK (payment_status IN ('SUCCESS', 'PENDING', 'FAILED'))
);


-- Verify tables

SHOW TABLES;

DESCRIBE students;
DESCRIBE courses;
DESCRIBE enrollments;
DESCRIBE payments;

