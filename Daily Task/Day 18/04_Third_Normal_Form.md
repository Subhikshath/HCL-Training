# Third Normal Form (3NF)

## 1. Introduction

Third Normal Form (3NF) is the final stage of our normalisation process.

A table is in 3NF when:

1. It is already in Second Normal Form (2NF).
2. It has no transitive dependencies.

## 2. What is Transitive Dependency?

A transitive dependency occurs when a non-key attribute depends on another non-key attribute instead of depending directly on the primary key.

In our 2NF Courses table:

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---:|
| C01 | Java | F01 | Ravi | 5000 |
| C02 | Python | F02 | Kumar | 4000 |
| C03 | SQL | F03 | Priya | 3000 |

Functional dependencies:

- Course_ID → Faculty_ID
- Faculty_ID → Faculty_Name

Therefore:

Course_ID → Faculty_ID → Faculty_Name

This is a transitive dependency.

## 3. Conversion to 3NF

To remove the transitive dependency, we separate faculty information into a new table.

### Table 1: Students

| Student_ID (PK) | Student_Name |
|---|---|
| 101 | Arun |
| 102 | Bala |
| 103 | Karthik |

### Table 2: Faculty

| Faculty_ID (PK) | Faculty_Name |
|---|---|
| F01 | Ravi |
| F02 | Kumar |
| F03 | Priya |

### Table 3: Courses

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|---|---|---|---:|
| C01 | Java | F01 | 5000 |
| C02 | Python | F02 | 4000 |
| C03 | SQL | F03 | 3000 |

### Table 4: Registrations

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 102 | C03 |
| 103 | C02 |

## 4. Result

The database now satisfies 3NF because:

- All tables satisfy 1NF.
- All tables satisfy 2NF.
- Partial dependencies have been removed.
- Transitive dependencies have been removed.
- Faculty details are stored separately.
- Foreign keys maintain relationships between tables.

The final database contains four tables:

1. Students
2. Faculty
3. Courses
4. Registrations

These tables form the final normalised database structure.