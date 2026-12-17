# Day 23 - Stream Pipelines and SQL Reports

## Objective
Convert written requirements into Java Stream pipelines and MySQL reports, then verify them against datasets with known answers.

## Stream Pipelines
`StreamPipelineLab.java` implements three requirements:
1. Filter active students with scores of at least 80, sort by score descending, and return names.
2. Calculate total sales by category.
3. Find the longest title containing the word `"java"` (case-insensitive).

The test data and expected values are built into the `main` method. Known-answer assertions use `AssertionError` on mismatch.

Run:
```powershell
javac src\main\java\StreamPipelineLab.java
java -cp src\main\java StreamPipelineLab
```

## SQL Reports
`sql_reports.sql` implements three reports from written requirements:
1. Revenue for completed orders in March 2026.
2. Top three categories by quantity sold.
3. Customers with at least two orders and total spend of at least 100.

`test_dataset.sql` creates isolated test tables and inserts known answers. `verify_reports.sql` shows result assertions and the two deliberate corrections logged below.

## Error and Correction Log
| Original issue | Corrected version |
|---|---|
| Filter used `score > 80`, excluding exactly 80 | Changed to `score >= 80` |
| Revenue report summed gross values instead of `quantity * unit_price` | Changed to line-item revenue |
| Category report omitted the quantity multiplier | Added `SUM(oi.quantity)` |

## Files
- `src/main/java/StreamPipelineLab.java`
- `sql_reports.sql`
- `test_dataset.sql`
- `verify_reports.sql`
