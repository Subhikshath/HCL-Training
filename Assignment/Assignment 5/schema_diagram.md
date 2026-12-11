

\# Assignment 5 – Database Schema



```mermaid

erDiagram

&#x20;   STUDENT ||--o{ ENROLLMENT : makes

&#x20;   COURSE ||--o{ ENROLLMENT : contains



&#x20;   STUDENT {

&#x20;       INT student\_id PK

&#x20;       VARCHAR student\_name

&#x20;       VARCHAR department

&#x20;       VARCHAR email

&#x20;       DATE admission\_date

&#x20;   }



&#x20;   COURSE {

&#x20;       INT course\_id PK

&#x20;       VARCHAR course\_name

&#x20;       VARCHAR category

&#x20;       DECIMAL course\_fee

&#x20;   }



&#x20;   ENROLLMENT {

&#x20;       INT enrollment\_id PK

&#x20;       INT student\_id FK

&#x20;       INT course\_id FK

&#x20;       DATE enrollment\_date

&#x20;       DECIMAL final\_score

&#x20;       VARCHAR status

&#x20;   }

```



\## Relationship explanation



\- One student can have many enrollments.

\- One course can have many enrollments.

\- Each enrollment belongs to exactly one student and one course.

\- Student and Course have a many-to-many relationship, resolved through the Enrollment table.



