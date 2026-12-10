
USE online_course_management;

-- =====================================
-- 1. ROLLBACK TRANSACTION
-- =====================================

START TRANSACTION;

INSERT INTO students
(student_id, student_name, department, email, admission_date)
VALUES
(99, 'Rollback Test Student', 'TEST',
 'rollback.test@example.com', CURRENT_DATE);

-- Verify before rollback
SELECT * FROM students WHERE student_id = 99;

-- Undo the insertion
ROLLBACK;

-- Verify after rollback (should return 0 rows)
SELECT * FROM students WHERE student_id = 99;


-- =====================================
-- 2. COMMIT TRANSACTION
-- =====================================

START TRANSACTION;

INSERT INTO students
(student_id, student_name, department, email, admission_date)
VALUES
(100, 'Commit Test Student', 'TEST',
 'commit.test@example.com', CURRENT_DATE);

-- Save the insertion permanently
COMMIT;

-- Verify after commit (should return 1 row)
SELECT * FROM students WHERE student_id = 100;

-- Clean up the test record after verification
DELETE FROM students WHERE student_id = 100;

SELECT 'Transaction testing completed' AS result;
