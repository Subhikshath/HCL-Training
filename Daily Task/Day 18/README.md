# Day 18 – Normalisation Workshop

## Project Overview

The Normalisation Workshop demonstrates how to convert a flat college registration spreadsheet into a properly structured relational database.

The original spreadsheet contains student information, courses, faculty details, and fees in a single table.

The objective is to reduce data redundancy, eliminate database anomalies, and improve data consistency by applying database normalisation.

## Project Structure

```text
Day 18/
│
├── 01_Original_Data.md
├── 02_First_Normal_Form.md
├── 03_Second_Normal_Form.md
├── 04_Third_Normal_Form.md
├── 05_ER_Diagram.md
└── README.md
```

## Normalisation Stages

### 1. Unnormalised Form (UNF)

The original spreadsheet contains multiple course names, faculty names, and fees in individual cells.

### 2. First Normal Form (1NF)

- Ensured that every cell contains a single atomic value.
- Converted multiple course registrations into separate rows.
- Introduced a composite primary key using Student_ID and Course_ID.

### 3. Second Normal Form (2NF)

- Removed partial dependencies.
- Separated student, course, and registration information into individual tables.
- Created Students, Courses, and Registrations tables.

### 4. Third Normal Form (3NF)

- Removed transitive dependencies.
- Separated faculty information into its own table.
- Created the final four-table database structure.

## Final Database Tables

| Table Name | Description |
|---|---|
| Students | Stores student information |
| Faculty | Stores faculty information |
| Courses | Stores course details, faculty reference, and fees |
| Registrations | Connects students with their registered courses |

## ER Diagram

The final ER diagram represents these relationships:

- Students to Registrations: One-to-Many
- Courses to Registrations: One-to-Many
- Faculty to Courses: One-to-Many

Refer to `05_ER_Diagram.md` for the complete ER diagram.

## Technologies and Concepts Used

- Database Management Systems (DBMS)
- Relational Database Design
- Database Normalisation
- Primary Keys and Foreign Keys
- Functional Dependencies
- ER Diagrams
- Markdown and Mermaid

## Conclusion

This workshop demonstrates the process of transforming an unnormalised college registration spreadsheet into a database structure that satisfies Third Normal Form (3NF).

The final design reduces unnecessary duplication, improves data consistency, and establishes clear relationships between database entities.