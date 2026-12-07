# Second Normal Form (2NF)

## 1. Introduction

Second Normal Form (2NF) is the next step in database normalisation.

A table is in 2NF when:

1. It is already in First Normal Form (1NF).
2. It has no partial dependencies.

## 2. What is Partial Dependency?

Partial dependency occurs when a non-key attribute depends on only a part of a composite primary key instead of the entire key.

In our 1NF table, the composite primary key is:

**(Student_ID, Course_ID)**

The dependencies are:

- Student_ID → Student_Name
- Course_ID → Course_Name, Faculty_ID, Faculty_Name, Fee

Student_Name depends only on Student_ID.

Course_Name, Faculty_ID, Faculty_Name, and Fee depend only on Course_ID.

Therefore, partial dependencies exist.

## 3. Conversion to 2NF

To remove partial dependencies, we divide the original table into three tables.

### Table 1: Students

| Student_ID (PK) | Student_Name |
|---|---|
| 101 | Arun |
| 102 | Bala |
| 103 | Karthik |

### Table 2: Courses

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---:|
| C01 | Java | F01 | Ravi | 5000 |
| C02 | Python | F02 | Kumar | 4000 |
| C03 | SQL | F03 | Priya | 3000 |

### Table 3: Registrations

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 102 | C03 |
| 103 | C02 |

## 4. Result

The tables satisfy 2NF because:

- All tables satisfy 1NF.
- Student details depend on the complete primary key of the Students table.
- Course details depend on the complete primary key of the Courses table.
- Registrations uses a composite primary key.
- Partial dependencies have been removed.

However, the Courses table still contains a transitive dependency:

**Course_ID → Faculty_ID → Faculty_Name**

We will remove this dependency in Third Normal Form (3NF).