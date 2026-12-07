# Student Management System – Assignment 2 (Modern Java)

## Overview
This program demonstrates modern Java features—including Java Records, Stream API terminal operations, `Optional`, switch expressions, and text blocks—to compute class performance metrics, safely query student records, assign letter grades, and format a report.

## Assignment Requirements Covered

### 1. Stream Pipeline for Metrics
- Calculates the number of passed students (`marks >= 50.0`) using `filter(...)` and `count()`.
- Computes the highest mark and average mark using `mapToDouble(Student::marks)` with `max()`, `average()`, and `.orElse(0.0)`.

### 2. Safe Lookup with `Optional<Student>`
- Searches for a student by ID using `filter(...)` and `findFirst()`, returning `Optional<Student>`.
- Transforms found records with `.map(...)` and handles missing IDs cleanly with `.orElse(...)`.

### 3. Switch Expression & Text Block Report
- Maps marks to grades (`A+`, `A`, `B`, `C`, `D`, `F`) using a Java `switch` expression.
- Builds a formatted multi-line report using a Java text block (`"""..."""`) and `.formatted(...)`.

## Project Structure

```text
StudentManagement2/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── org/
    │   │       └── example/
    │   │           └── StudentManagement2.java
    │   └── resources/
    └── test/
        └── java/