
# Day 13 - Product Filter Engine

## Objective
Build a Product Filter Engine using Java Functional Interfaces and Lambda Expressions.

## Concepts Used

1. Predicate
    - Filters products based on price, category, and availability.
    - Combines multiple conditions using and().

2. Function
    - Transforms product names into uppercase.
    - Uses andThen() for function chaining.

3. Consumer
    - Prints product details using System.out::println.

4. Supplier
    - Creates a default product using a factory method.

5. Method References
    - Product::isInStock
    - Product::getName
    - String::toUpperCase
    - System.out::println
    - ProductFilterEngine::createDefaultProduct

## Project Structure

```text
Day 13/
├── src/
│   └── main/
│       └── java/
│           ├── Product.java
│           └── ProductFilterEngine.java
└── README.md
```

## How to Run

Compile:

```bash
javac src/main/java/Product.java src/main/java/ProductFilterEngine.java
```

Run:

```bash
java -cp src/main/java ProductFilterEngine
```

## Expected Result

- Displays all products.
- Filters products using combined conditions.
- Converts product names to uppercase.
- Creates a default product using Supplier.

## Status

Completed successfully.
