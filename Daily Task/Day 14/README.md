
# Day 14 - Sales Analytics

## Objective
Analyze 1,000 sales orders using Java Stream API and Collectors.

## Features Implemented

### 1. Revenue by Category
- Uses `groupingBy()`.
- Uses `summingDouble()` to calculate total revenue for each category.

### 2. Top 3 Customers
- Groups orders by customer name.
- Calculates total revenue per customer.
- Sorts customers by revenue in descending order.
- Displays the top 3 customers.

### 3. Order Partitioning
- Uses `partitioningBy()`.
- Separates completed orders from orders with other statuses.

### 4. Average Basket Size
- Uses `averagingInt()`.
- Calculates the average quantity of products per order.

### 5. Comma-Joined Product List
- Uses `map()` and `distinct()`.
- Uses `joining()` to create a comma-separated list of unique products.

### 6. Sequential vs Parallel Processing
- Uses `stream()` for sequential processing.
- Uses `parallelStream()` for parallel processing.
- Compares execution time using `System.nanoTime()`.
- Verifies that both approaches return the same result.

## Concepts Used
- Java Stream API
- Collectors
- groupingBy()
- summingDouble()
- partitioningBy()
- averagingInt()
- joining()
- Sorting and limiting
- Sequential Streams
- Parallel Streams
- CPU-intensive calculations

## Project Structure

```text
Day 14/
├── src/
│   └── main/
│       └── java/
│           ├── Order.java
│           └── SalesAnalytics.java
└── README.md
```

## How to Run

Compile:

```bash
javac src/main/java/Order.java src/main/java/SalesAnalytics.java
```

Run:

```bash
java -cp src/main/java SalesAnalytics
```

## Sample Execution Results

- Total orders: 1,000
- Completed orders: 327
- Other orders: 673
- Average basket size: 2.995
- Unique products: 8

Performance from one test run:
- Sequential: 14 ms
- Parallel: 7 ms

Note: Execution times vary depending on system load and hardware.

## Status
Completed successfully.
