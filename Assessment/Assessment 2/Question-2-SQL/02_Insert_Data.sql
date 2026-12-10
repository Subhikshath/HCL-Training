
USE online_course_management;


-- INSERT 11 STUDENTS
-- Student 11 has no enrollment, for LEFT JOIN demonstration.

INSERT INTO students VALUES
(1, 'Arun Kumar', 'CSE', 'arun@example.com', '2025-06-10'),
(2, 'Bala Murugan', 'ECE', 'bala@example.com', '2025-06-11'),
(3, 'Charan Raj', 'IT', 'charan@example.com', '2025-06-12'),
(4, 'Divya Sri', 'CSE', 'divya@example.com', '2025-06-13'),
(5, 'Ezhil Selvan', 'MECH', 'ezhil@example.com', '2025-06-14'),
(6, 'Farah Ahmed', 'ECE', 'farah@example.com', '2025-06-15'),
(7, 'Gokul Raj', 'IT', 'gokul@example.com', '2025-06-16'),
(8, 'Harini Devi', 'CSE', 'harini@example.com', '2025-06-17'),
(9, 'Irfan Ali', 'MECH', 'irfan@example.com', '2025-06-18'),
(10, 'Janani M', 'IT', 'janani@example.com', '2025-06-19'),
(11, 'Kavin Raj', 'CSE', 'kavin@example.com', '2025-06-20');


-- INSERT 5 COURSES

INSERT INTO courses VALUES
(101, 'Java Programming', 'Programming', 12000),
(102, 'SQL and Database Design', 'Database', 8000),
(103, 'Web Development', 'Development', 15000),
(104, 'Python for Data Science', 'Data Science', 18000),
(105, 'Cloud Fundamentals', 'Cloud', 22000);


-- INSERT 15 ENROLLMENTS

INSERT INTO enrollments VALUES
(1001, 1, 101, '2026-01-05', 'COMPLETED'),
(1002, 1, 102, '2026-01-07', 'ENROLLED'),
(1003, 2, 101, '2026-01-08', 'ENROLLED'),
(1004, 2, 103, '2026-01-09', 'ENROLLED'),
(1005, 3, 104, '2026-01-10', 'COMPLETED'),
(1006, 3, 102, '2026-01-11', 'ENROLLED'),
(1007, 4, 103, '2026-01-12', 'COMPLETED'),
(1008, 4, 101, '2026-01-13', 'ENROLLED'),
(1009, 5, 105, '2026-01-14', 'ENROLLED'),
(1010, 6, 104, '2026-01-15', 'COMPLETED'),
(1011, 6, 103, '2026-01-16', 'ENROLLED'),
(1012, 7, 102, '2026-01-17', 'ENROLLED'),
(1013, 8, 101, '2026-01-18', 'COMPLETED'),
(1014, 9, 105, '2026-01-19', 'ENROLLED'),
(1015, 10, 104, '2026-01-20', 'ENROLLED');


-- INSERT 15 PAYMENTS

INSERT INTO payments VALUES
(5001, 1001, 12000, '2026-01-05', 'SUCCESS'),
(5002, 1002, 8000, NULL, 'PENDING'),
(5003, 1003, 12000, '2026-01-08', 'SUCCESS'),
(5004, 1004, 15000, '2026-01-09', 'FAILED'),
(5005, 1005, 18000, '2026-01-10', 'SUCCESS'),
(5006, 1006, 8000, NULL, 'PENDING'),
(5007, 1007, 15000, '2026-01-12', 'SUCCESS'),
(5008, 1008, 12000, NULL, 'PENDING'),
(5009, 1009, 22000, '2026-01-14', 'SUCCESS'),
(5010, 1010, 18000, '2026-01-15', 'SUCCESS'),
(5011, 1011, 15000, NULL, 'FAILED'),
(5012, 1012, 8000, '2026-01-17', 'SUCCESS'),
(5013, 1013, 12000, '2026-01-18', 'SUCCESS'),
(5014, 1014, 22000, NULL, 'PENDING'),
(5015, 1015, 18000, '2026-01-20', 'SUCCESS');


-- VERIFY RECORD COUNTS

SELECT COUNT(*) AS total_students FROM students;
SELECT COUNT(*) AS total_courses FROM courses;
SELECT COUNT(*) AS total_enrollments FROM enrollments;
SELECT COUNT(*) AS total_payments FROM payments;
