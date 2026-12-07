# College Registration System – Original Data

## 1. Introduction

A college maintains student registration information in a spreadsheet. The spreadsheet stores student details, course details, faculty information, and fees together in a single table.

This is the original unnormalised data (UNF).

## 2. Original Spreadsheet (UNF)

| Student_ID | Student_Name | Courses | Faculty | Fees |
|---|---|---|---|---|
| 101 | Arun | Java, Python | Ravi, Kumar | 5000, 4000 |
| 102 | Bala | Java, SQL | Ravi, Priya | 5000, 3000 |
| 103 | Karthik | Python | Kumar | 4000 |

## 3. Problems in the Original Data

1. Multiple course names are stored in a single cell.
2. Multiple faculty names are stored in a single cell.
3. Multiple fee values are stored in a single cell.
4. Searching and updating individual course details is difficult.
5. Repeated information can cause data redundancy.
6. The structure can lead to insertion, update, and deletion anomalies.

## 4. Business Rules and Assumptions

1. Each student can register for multiple courses.
2. Each course can have multiple students.
3. Each course is assigned to one faculty member.
4. Each course has one standard fee.
5. Every student has a unique Student_ID.
6. Every course has a unique Course_ID.
7. Every faculty member has a unique Faculty_ID.

## 5. Objective

The objective is to convert the original unnormalised spreadsheet into a well-structured relational database.

The normalisation process will follow these stages:

- First Normal Form (1NF)
- Second Normal Form (2NF)
- Third Normal Form (3NF)

Finally, an Entity Relationship Diagram (ER Diagram) will represent the relationships between the database tables.