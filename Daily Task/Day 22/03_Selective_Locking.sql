USE bank_lab;

-- Reset and demonstrate the fix
UPDATE accounts SET balance = 1000.00 WHERE account_id = 1;

-- ==================== SESSION A ====================
-- Run this block in the first mysql session.
START TRANSACTION;
SELECT balance FROM accounts WHERE account_id = 1 FOR UPDATE;
UPDATE accounts SET balance = balance + 100.00 WHERE account_id = 1;
COMMIT;

-- ==================== SESSION B ====================
-- Run this block in the second mysql session only after Session A has locked.
START TRANSACTION;
-- This waits until Session A commits
SELECT balance FROM accounts WHERE account_id = 1 FOR UPDATE;
UPDATE accounts SET balance = balance + 50.00 WHERE account_id = 1;
COMMIT;

-- Result is 1150
SELECT balance AS locked_update_result FROM accounts WHERE account_id = 1;
