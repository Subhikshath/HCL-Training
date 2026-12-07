# Day 19 – Employee and Department Database

## Project Overview
Created a relational database using MySQL to manage employee and department information. Practised SQL filtering, sorting, joins, grouping, and safe database updates.

## Technologies Used
- MySQL 8.0
- SQL
- Visual Studio Code

## Database Structure

Database: `employee_management`

### 1. Departments Table
- department_id – Primary Key
- department_name – Department name

### 2. Employees Table
- employee_id – Primary Key
- employee_name – Employee name
- salary – Employee salary
- department_id – Foreign Key referencing departments

## Dataset
- 5 departments
- 30 employees

## SQL Concepts Practised
1. SELECT and WHERE
2. Comparison operators
3. BETWEEN
4. LIKE
5. IN
6. ORDER BY ASC and DESC
7. LIMIT
8. INNER JOIN
9. LEFT JOIN
10. GROUP BY
11. COUNT
12. UPDATE
13. START TRANSACTION
14. COMMIT
15. ROLLBACK

## Safe Update Practice
Performed employee salary updates inside transactions.

- Used ROLLBACK to undo an update.
- Used COMMIT to permanently save an update.
- Used WHERE conditions to target specific employees.

## Learning Outcomes
- Created relational tables with primary and foreign keys.
- Inserted and managed employee records.
- Retrieved filtered and sorted data.
- Combined information from multiple tables.
- Grouped records and calculated department-wise employee counts.
- Practised safe database updates using transactions.

## Project Folder Structure

```text
Day 19/
├── 01_Create_Tables.sql
├── 02_Insert_Data.sql
├── 03_Filtering_Sorting_Queries.sql
├── 04_Safe_Updates_Transaction.sql
└── README.md
```

## How to Execute
Execute the SQL files in this order:

1. `01_Create_Tables.sql`
2. `02_Insert_Data.sql`
3. `03_Filtering_Sorting_Queries.sql`
4. `04_Safe_Updates_Transaction.sql`
