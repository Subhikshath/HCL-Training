CREATE DATABASE IF NOT EXISTS bank_lab;
USE bank_lab;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL CHECK (balance >= 0)
) ENGINE=InnoDB;

TRUNCATE TABLE accounts;

INSERT INTO accounts VALUES
(1, 'Arun', 5000.00),
(2, 'Divya', 2500.00);

-- Successful transfer: debit 500 from account 1 and credit account 2
START TRANSACTION;
UPDATE accounts SET balance = balance - 500.00 WHERE account_id = 1;
UPDATE accounts SET balance = balance + 500.00 WHERE account_id = 2;
COMMIT;

SELECT * FROM accounts;

-- Forced failure transfer
START TRANSACTION;
UPDATE accounts SET balance = balance - 1000.00 WHERE account_id = 1;
-- Simulate failure before the credit
ROLLBACK;

SELECT * FROM accounts;
