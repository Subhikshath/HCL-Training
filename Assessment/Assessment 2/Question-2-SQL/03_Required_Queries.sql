
USE online_course_management;

-- 1. Display students from CSE department
SELECT *
FROM students
WHERE department = 'CSE';

-- 2. Courses with fees between 5000 and 20000
SELECT *
FROM courses
WHERE course_fee BETWEEN 5000 AND 20000;

-- 3. INNER JOIN: Students enrolled in more than one course
SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS course_count
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;

-- 4. LEFT JOIN: Display all students, including those without enrollment
SELECT
    s.student_id,
    s.student_name,
    e.enrollment_id,
    e.status
FROM students s
LEFT JOIN enrollments e
    ON s.student_id = e.student_id
ORDER BY s.student_id, e.enrollment_id;

-- 5. Course-wise enrollment report
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS enrollment_count
FROM courses c
LEFT JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY enrollment_count DESC;

-- 6. Courses having more than 3 enrollments
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS enrollment_count
FROM courses c
INNER JOIN enrollments e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- 7. Total successful payment revenue
SELECT
    COALESCE(SUM(amount), 0) AS successful_revenue
FROM payments
WHERE payment_status = 'SUCCESS';

-- 8. Create a student-course-payment view
CREATE OR REPLACE VIEW student_course_payment_view AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id
LEFT JOIN payments p
    ON e.enrollment_id = p.enrollment_id;

-- Display view
SELECT * FROM student_course_payment_view;

-- 9. Create index on student_id
CREATE INDEX idx_enrollments_student_id
ON enrollments(student_id);

-- Verify index
SHOW INDEX FROM enrollments;

-- 10. Display unpaid, pending or failed payments
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    p.payment_status,
    p.amount
FROM students s
INNER JOIN enrollments e
    ON s.student_id = e.student_id
INNER JOIN courses c
    ON e.course_id = c.course_id
LEFT JOIN payments p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_id IS NULL
   OR p.payment_status <> 'SUCCESS';
