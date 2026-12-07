# First Normal Form (1NF)

## 1. Introduction

First Normal Form (1NF) is the first step in database normalisation.

A table is in 1NF when every column contains atomic values, meaning each cell contains only one value.

## 2. Rules of 1NF

1. Each cell must contain a single value.
2. Each row must represent one record.
3. There should be no repeating groups or multiple values in a column.

## 3. Conversion to 1NF

In the original spreadsheet, multiple courses, faculty names, and fees were stored in a single cell.

To achieve 1NF, each student-course registration is stored in a separate row.

| Student_ID | Student_Name | Course_ID | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---|---|---:|
| 101 | Arun | C01 | Java | F01 | Ravi | 5000 |
| 101 | Arun | C02 | Python | F02 | Kumar | 4000 |
| 102 | Bala | C01 | Java | F01 | Ravi | 5000 |
| 102 | Bala | C03 | SQL | F03 | Priya | 3000 |
| 103 | Karthik | C02 | Python | F02 | Kumar | 4000 |

## 4. Primary Key

The combination of Student_ID and Course_ID uniquely identifies each registration record.

**Composite Primary Key:** (Student_ID, Course_ID)

## 5. Result

The table now satisfies 1NF because:

- Every cell contains a single value.
- There are no multi-valued columns.
- Each row represents one student-course registration.

However, some information is repeated, such as student names, course names, and faculty names.

These repetitions will be addressed in the next normalisation stages.