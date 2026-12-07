# Day 16 – Price Aggregator

## Objective
To build a Java-based Price Aggregator that fetches product prices from three simulated suppliers and compares sequential and concurrent execution using Java concurrency features.

## Features
- Fetch product prices from three simulated suppliers.
- Simulate supplier response delays using `Thread.sleep()`.
- Perform sequential price fetching.
- Perform concurrent execution using `ExecutorService` and `Callable`.
- Perform asynchronous execution using `CompletableFuture`.
- Wait for all asynchronous tasks using `CompletableFuture.allOf()`.
- Handle supplier failures using `exceptionally()`.
- Find the lowest available product price.
- Compare execution times of all three approaches.

## Project Structure
```text
Day 16/
├── src/
│   └── main/
│       └── java/
│           ├── Supplier.java
│           ├── PriceService.java
│           └── PriceAggregator.java
└── README.md
```

## Technologies Used
- Java 17
- Java Concurrency API
- ExecutorService
- Callable
- Future
- CompletableFuture
- Exception Handling

## Execution Approaches

### 1. Sequential Execution
Fetches prices from suppliers one after another. Each supplier must finish before the next supplier starts.

### 2. ExecutorService with Callable
Uses a fixed thread pool to execute supplier tasks concurrently. Callable returns the supplier's price, and Future retrieves the result.

### 3. CompletableFuture
Uses `CompletableFuture.supplyAsync()` to execute supplier tasks asynchronously. `allOf()` waits for all tasks to complete, and `exceptionally()` handles supplier failures.

## Sample Output

```text
========== SEQUENTIAL EXECUTION ==========
Supplier A: 50000.0
Supplier B: 48000.0
Supplier C: 52000.0
Sequential Time: 4542 ms

========== EXECUTOR SERVICE ==========
Supplier A: 50000.0
Supplier B: 48000.0
Supplier C: 52000.0
ExecutorService Time: 1814 ms

========== COMPLETABLE FUTURE ==========
Handled error: Supplier C failed!
Supplier A: 50000.0
Supplier B: 48000.0
Failed Supplier: Failed
CompletableFuture Time: 1830 ms

========== PRICE COMPARISON ==========
Lowest Price: Supplier B - 48000.0
```

*Execution times may vary depending on the system.*

## Performance Comparison

| Approach | Execution Time |
|---|---:|
| Sequential | 4542 ms |
| ExecutorService | 1814 ms |
| CompletableFuture | 1830 ms |

## Key Learnings
- Understanding sequential and concurrent execution.
- Using Callable to return results from tasks.
- Managing threads with ExecutorService.
- Retrieving asynchronous results using Future.
- Using CompletableFuture for asynchronous programming.
- Waiting for multiple tasks using allOf().
- Handling asynchronous exceptions using exceptionally().
- Measuring program execution time.

## Conclusion
This project demonstrates how Java concurrency improves performance when fetching data from multiple slow suppliers. Concurrent execution using ExecutorService and CompletableFuture significantly reduces total waiting time compared to sequential execution. It also demonstrates how supplier failures can be handled without stopping the entire price aggregation process.
