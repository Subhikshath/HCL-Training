

\# Assignment 5 – SQL and Database



\## Project Overview



This project implements a Student, Course and Enrollment Management Database using MySQL.



It demonstrates relational database design, SQL queries, joins, aggregate functions, normalization and transaction management.



\## Technologies



\- MySQL 8.0

\- SQL

\- Relational Database Management System (RDBMS)



\## Database Structure



Database: `assignment5\_student\_course\_db`



\### Tables



1\. Student – stores student details.

2\. Course – stores available courses.

3\. Enrollment – connects students with courses and stores enrollment details and scores.



See \[schema\_diagram.md](schema\_diagram.md) for the ER diagram.



\## Assignment Requirements



| No. | Requirement | Implementation |

|---|---|---|

| 1 | Create Student, Course and Enrollment tables | Primary keys and foreign keys |

| 2 | Insert at least 10 students and 5 courses | 10 students, 5 courses and 14 enrollments |

| 3 | SELECT queries | WHERE, IN, BETWEEN and LIKE |

| 4 | JOIN queries | INNER JOIN and LEFT JOIN |

| 5 | Course-wise report | GROUP BY, HAVING, COUNT and AVG |

| 6 | Transactions | COMMIT and ROLLBACK in a separate test database |



\## SQL Concepts



\- Primary Key and Foreign Key

\- NOT NULL, UNIQUE and CHECK constraints

\- SELECT and WHERE

\- IN, BETWEEN and LIKE

\- INNER JOIN and LEFT JOIN

\- GROUP BY and HAVING

\- COUNT and AVG

\- Transactions

\- COMMIT and ROLLBACK



\## Normalization



The database follows the principles of normalization.



\### First Normal Form (1NF)

Each column stores a single value, and each table has a primary key. Repeating groups are avoided.



\### Second Normal Form (2NF)

Every non-key attribute depends on the whole primary key. The Enrollment table uses a single-column primary key, and its attributes describe that enrollment.



\### Third Normal Form (3NF)

Non-key attributes depend on the key, not on other non-key attributes. Student details are kept in Student, course details in Course, and enrollment-specific details in Enrollment.



The many-to-many relationship between Student and Course is resolved using the Enrollment table.



\## Transaction Behavior



A separate database named `assignment5\_transaction\_test\_db` is used for transaction demonstrations.



\- START TRANSACTION begins a transaction.

\- ROLLBACK cancels an uncommitted insertion.

\- COMMIT saves an insertion permanently.



The test records use dedicated IDs 9001 and 9002.



\## How to Execute



1\. Install and start MySQL 8.0 or later.

2\. Open PowerShell in this project folder.

3\. Connect to MySQL:



&#x20;  `mysql -u root -p`



4\. Run the script:



&#x20;  `SOURCE Assignment5.sql;`



The script creates the databases and tables, inserts sample records, executes the required queries and demonstrates transactions.



\## Expected Verification Counts



| Table | Expected records |

|---|---:|

| Student | 10 |

| Course | 5 |

| Enrollment | 14 |



\## Query Outputs



The SQL script prints the query results in the MySQL terminal. The captured output can be saved as `query\_outputs.txt` when executing the script.



\## Author



HCL Training – Assignment 5



