# Day 22 - Bank Transfer Transactions and Concurrency

## Objective
Demonstrate MySQL transaction control, forced rollback, lost updates across two sessions, and prevention with `SELECT ... FOR UPDATE`.

## Setup
Run `01_Bank_Transfer_Lab.sql` in MySQL 8.0. The script creates an InnoDB database named `bank_lab`.

## Bank Transfer
The account schema contains account numbers, owners, and balances.

Successful transfer:
1. Start `START TRANSACTION`.
2. Debit the source account.
3. Credit the destination account.
4. Use `COMMIT`.

Failed transfer:
1. Start `START TRANSACTION`.
2. Debit the source account.
3. Simulate an account-not-found or insufficient-funds failure.
4. Use `ROLLBACK`.

## Demonstrating a Lost Update

Open **Session A** and **Session B**.

1. Reset account A1 to 1000.
2. In both sessions run `START TRANSACTION`.
3. A reads 1000 and updates to 1100.
4. B reads 1000 and updates to 1050.
5. A commits 1100.
6. B commits 1050.
7. The A-side credit of 100 is lost.

`02_Lost_Update.sql` contains separate commands labeled for the two sessions.

## Preventing a Lost Update

1. Both sessions start a transaction.
2. Session A locks the row with `SELECT ... FOR UPDATE`.
3. Session B executes `SELECT ... FOR UPDATE` and waits for the lock.
4. After A commits, B continues with the latest committed balance.
5. The combined result is 1150 instead of a lost update.

`03_Selective_Locking.sql` contains the row-lock sequence.

## Files
- `01_Bank_Transfer_Lab.sql`
- `02_Lost_Update.sql`
- `03_Selective_Locking.sql`
