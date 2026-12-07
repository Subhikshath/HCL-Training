# Day 9 – Generic Toolkit

## Project Overview

This project demonstrates Java Generics, bounded type parameters, wildcard methods, file handling, and resource management using try-with-resources.

It combines different Java concepts into a single application called **Generic Toolkit**.

## Concepts Implemented

### 1. Generic Pair Class
- Created a generic `Pair<K, V>` class.
- Stores two values of different data types.

### 2. Bounded Generic Box
- Created a `Box<T extends Number>` class.
- Accepts numeric types such as Integer, Double, and Float.
- Converts the stored value into a double.

### 3. Generic Maximum Method
- Implemented a generic `max()` method.
- Uses `Comparable<T>` to compare two values.
- Works with comparable types such as Integer and String.

### 4. Wildcard Methods
Implemented three wildcard methods:

- `List<?>` – accepts a list of any data type.
- `List<? extends Number>` – reads numeric values and calculates their sum.
- `List<? super Integer>` – adds Integer values to a list.

### 5. CSV File Reading
- Reads product information from `products.csv`.
- Uses `BufferedReader` and `FileReader`.
- Uses try-with-resources to automatically close the file.

### 6. Custom AutoCloseable Resource
- Created a custom resource class implementing `AutoCloseable`.
- Demonstrates automatic resource closing.
- Shows that resources are closed in reverse order of declaration.

## Project Structure

```text
Day 9/
│
├── src/
│   └── main/
│       └── java/
│           └── GenericToolkit.java
│
├── products.csv
│
└── README.md
```

## Technologies Used

- Java 17
- Java Generics
- Java Collections Framework
- File Handling
- Exception Handling
- Try-with-Resources

## How to Run

Open the terminal inside the `Day 9` project folder.

### Step 1: Compile

```bash
javac src/main/java/GenericToolkit.java
```

### Step 2: Execute

```bash
java -cp src/main/java GenericToolkit
```

Make sure `products.csv` is present in the project root directory before execution.

## Expected Output

The program demonstrates:

- Generic Pair values
- Bounded Box values
- Maximum values
- Wildcard list operations
- Product details read from CSV
- Automatic resource closing order

## Learning Outcome

Through this project, I learned how to implement Java Generics, use bounded type parameters and wildcards, process CSV files using try-with-resources, and manage custom resources using the AutoCloseable interface.