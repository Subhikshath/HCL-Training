# Day 24 Test Verification

Verify each query as follows:

| Question | Verification |
|---|---|
| 1 | Manager names match `employees.manager_id`; no employee is compared with itself. |
| 2 | Ordered descending; no more than five rows. |
| 3 | Every returned customer has zero matching orders. |
| 4 | Revenue equals `SUM(quantity * unit_price)` for each category. |
| 5 | Every returned average is strictly greater than 5000. |
| 6 | Every returned count is strictly greater than 2. |
| 7 | Months are unique and ordered chronologically. |
| 8 | Returned products have no order-item row. |
| 9 | Output has no duplicate item rows within the UNION result. |
| 10 | Every returned spend is strictly greater than 4000. |
