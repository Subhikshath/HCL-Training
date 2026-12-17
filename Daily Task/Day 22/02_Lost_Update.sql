USE bank_lab;

-- Run once before the demonstration
UPDATE accounts SET balance = 1000.00 WHERE account_id = 1;

-- ==================== SESSION A ====================
-- Run this block in the first mysql session and do not commit yet.
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 1;
-- A expects 1000 and adds 100
UPDATE accounts SET balance = 1100.00 WHERE account_id = 1;
-- Keep this transaction open; then run Session B below.
-- COMMIT;

-- ==================== SESSION B ====================
-- Run this block in the second mysql session.
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 1;
-- B expected 1000 and adds 50
UPDATE accounts SET balance = 1050.00 WHERE account_id = 1;
COMMIT;

-- Result is 1050: A's 100 update was lost
SELECT balance AS lost_update_result FROM accounts WHERE account_id = 1;
