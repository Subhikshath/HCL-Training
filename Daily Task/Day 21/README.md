# Day 21 – Database Constraints, Indexing and Views

## Objective
Improve the existing employee_management database by implementing database constraints, composite indexing, reporting views and cascading delete operations.

## Tasks Completed

### 1. Database Constraints
- Added CHECK constraint to ensure employee salary is greater than zero.
- Added CHECK constraint to prevent empty employee names.
- Added CHECK constraint to prevent empty department names.
- Tested invalid records to verify that constraints reject bad data.
- Verified existing PRIMARY KEY, FOREIGN KEY, NOT NULL and UNIQUE constraints.

### 2. Composite Index
Created a composite index on:
- department_id
- salary

Index name: `idx_department_salary`

Compared query execution plans using EXPLAIN before and after index creation.

### 3. Reporting View
Created the view `employee_department_report`.

The view combines employee information with department names using an INNER JOIN.

### 4. Cascading Delete
Created separate test tables with an ON DELETE CASCADE foreign key.

Verified that deleting a department automatically deletes its associated employee record.

Removed the test tables after verification.

## Deliverables
- `constraints.sql`
- `README.md`
- `EXPLAIN_Screenshots/01_EXPLAIN_Before_Index.png`
- `EXPLAIN_Screenshots/02_EXPLAIN_After_Index.png`

## Database
`employee_management`

## Status
Day 21 completed.