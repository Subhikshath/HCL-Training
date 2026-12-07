# Entity Relationship Diagram (ER Diagram)

## 1. Introduction

An Entity Relationship Diagram (ER Diagram) represents the structure of a database.

It shows entities, their attributes, primary keys, foreign keys, and relationships.

## 2. Entities and Attributes

### 1. Students

- Student_ID (Primary Key)
- Student_Name

### 2. Faculty

- Faculty_ID (Primary Key)
- Faculty_Name

### 3. Courses

- Course_ID (Primary Key)
- Course_Name
- Faculty_ID (Foreign Key)
- Fee

### 4. Registrations

- Student_ID (Primary Key, Foreign Key)
- Course_ID (Primary Key, Foreign Key)

## 3. Entity Relationships

1. One student can have many registrations.
2. One course can have many registrations.
3. One faculty member can teach many courses.

## 4. ER Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ REGISTRATIONS : makes
    COURSES ||--o{ REGISTRATIONS : contains
    FACULTY ||--o{ COURSES : teaches

    STUDENTS {
        int Student_ID PK
        string Student_Name
    }

    FACULTY {
        string Faculty_ID PK
        string Faculty_Name
    }

    COURSES {
        string Course_ID PK
        string Course_Name
        string Faculty_ID FK
        decimal Fee
    }

    REGISTRATIONS {
        int Student_ID PK, FK
        string Course_ID PK, FK
    }
```

## 5. Conclusion

The ER diagram represents the final 3NF database structure.

The four entities are connected using primary keys and foreign keys.

This structure reduces data redundancy and maintains data consistency.