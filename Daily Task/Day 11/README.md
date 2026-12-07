# Day 11 – Prompt & Review Drill

## Project Overview

This project demonstrates how prompt quality affects AI-generated Java code and the importance of reviewing generated code before using it.

The project compares a Student POJO generated from a vague prompt with another generated from a specific prompt. It also implements and reviews a StudentService class.

## Concepts Covered

- Prompt engineering
- Java POJO
- Encapsulation
- Constructors
- Getters and setters
- Input validation
- ArrayList
- CRUD operations
- Exception handling
- Code review

## Project Structure

```text
Day 11/
├── src/
│   └── main/
│       └── java/
│           ├── Student.java
│           ├── StudentSpecific.java
│           └── StudentService.java
├── ReviewReport.md
└── README.md
```

## How to Run

Compile:

```bash
javac src/main/java/Student.java src/main/java/StudentSpecific.java src/main/java/StudentService.java
```

Execute:

```bash
java -cp src/main/java StudentService
```

## Deliverables

1. Student POJO generated using a vague prompt.
2. Student POJO generated using a specific prompt.
3. StudentService implementation.
4. Code review report containing at least five issues and fixes.
5. Project documentation.

## Learning Outcomes

- Understood the difference between vague and specific prompts.
- Learned how prompt engineering affects code generation.
- Practiced reviewing AI-generated Java code.
- Identified and fixed coding issues.
- Improved understanding of Java POJOs and CRUD operations.