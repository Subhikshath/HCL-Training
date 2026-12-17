USE stream_sql_test;

-- Report 1: March 2026 completed-order revenue
SELECT SUM(oi.quantity * oi.unit_price) AS march_completed_revenue
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.status = 'COMPLETED'
  AND o.order_date >= '2026-03-01'
  AND o.order_date < '2026-04-01';

-- Report 2: Top three categories by units sold
SELECT c.category_name, SUM(oi.quantity) AS units_sold
FROM categories c
JOIN products p ON p.category_id = c.category_id
JOIN order_items oi ON oi.product_id = p.product_id
JOIN orders o ON o.order_id = oi.order_id
WHERE o.status = 'COMPLETED'
GROUP BY c.category_id, c.category_name
ORDER BY units_sold DESC
LIMIT 3;

-- Report 3: Repeat, high-value completed customers
SELECT c.customer_id, c.customer_name,
       COUNT(DISTINCT o.order_id) AS order_count,
       SUM(oi.quantity * oi.unit_price) AS total_spend
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
JOIN order_items oi ON oi.order_id = o.order_id
WHERE o.status = 'COMPLETED'
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(DISTINCT o.order_id) >= 2
   AND SUM(oi.quantity * oi.unit_price) >= 100;
