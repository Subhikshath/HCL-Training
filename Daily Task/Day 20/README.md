# Day 20 – E-commerce Reporting Database

## Project Overview
This project focuses on creating an E-commerce Reporting Database using MySQL. It demonstrates SQL joins, aggregate functions, grouping, filtering, self joins, and set operations to generate business reports.

## Technologies Used
- MySQL 8.0
- SQL
- IntelliJ IDEA

## Database Name
`ecommerce_reporting`

## Database Tables
1. customers
2. categories
3. suppliers
4. products
5. orders
6. order_items
7. employees

## Reporting Queries

| No. | Reporting Task | SQL Concepts |
|---|---|---|
| 1 | Customers who never placed orders | LEFT JOIN, IS NULL |
| 2 | Total revenue per category | JOIN, GROUP BY, SUM |
| 3 | Categories with average order revenue above 5000 | Subquery, GROUP BY, HAVING, AVG |
| 4 | Employee and manager pairs | SELF JOIN |
| 5 | Combined list of products and suppliers | UNION |
| 6 | Total orders per customer | LEFT JOIN, GROUP BY, COUNT |
| 7 | Top 5 best-selling products | JOIN, GROUP BY, ORDER BY, LIMIT |
| 8 | Customers who placed more than 2 orders | GROUP BY, HAVING, COUNT |
| 9 | Monthly revenue report | DATE_FORMAT, GROUP BY, SUM |
| 10 | Products that have never been ordered | LEFT JOIN, IS NULL |

## Project Files
- `01_Create_Tables.sql` – Creates the database and tables.
- `02_Insert_Data.sql` – Inserts sample records.
- `03_Reporting_Queries.sql` – Contains all 10 reporting queries.
- `README.md` – Project documentation.

## Key Learning Outcomes
- Creating relational database tables with primary and foreign keys.
- Understanding INNER JOIN and LEFT JOIN.
- Using GROUP BY and HAVING for report generation.
- Applying aggregate functions such as SUM, AVG, and COUNT.
- Understanding SELF JOIN and UNION.
- Generating monthly revenue reports using date functions.
- Identifying records that do not have matching relationships.

## How to Execute
Execute the SQL files in this order:

1. `01_Create_Tables.sql`
2. `02_Insert_Data.sql`
3. `03_Reporting_Queries.sql`

The scripts can be executed using the MySQL command-line client with the SOURCE command.

## Conclusion
This project demonstrates practical SQL skills by building an e-commerce database and generating business reports using different SQL concepts.