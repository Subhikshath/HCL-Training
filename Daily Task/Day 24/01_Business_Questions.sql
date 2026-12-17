USE ecommerce_reporting;

-- 1. Active employees and their manager names
SELECT e.employee_name AS employee, m.employee_name AS manager
FROM employees e LEFT JOIN employees m ON e.manager_id = m.employee_id;

-- 2. Top five products by revenue
SELECT p.product_name, SUM(oi.quantity * oi.unit_price) AS revenue
FROM products p JOIN order_items oi ON oi.product_id = p.product_id
GROUP BY p.product_id, p.product_name
ORDER BY revenue DESC LIMIT 5;

-- 3. Customers who have placed no orders
SELECT c.customer_id, c.customer_name
FROM customers c LEFT JOIN orders o ON o.customer_id = c.customer_id
WHERE o.order_id IS NULL;

-- 4. Total revenue by category
SELECT c.category_name, SUM(oi.quantity * oi.unit_price) AS revenue
FROM categories c JOIN products p ON p.category_id = c.category_id
JOIN order_items oi ON oi.product_id = p.product_id
GROUP BY c.category_id, c.category_name
ORDER BY revenue DESC;

-- 5. Categories with average order revenue above 5000
SELECT category_name, AVG(order_revenue) AS average_revenue
FROM (
  SELECT c.category_id, c.category_name, o.order_id,
         SUM(oi.quantity * oi.unit_price) AS order_revenue
  FROM categories c JOIN products p ON p.category_id = c.category_id
  JOIN order_items oi ON oi.product_id = p.product_id
  JOIN orders o ON o.order_id = oi.order_id
  GROUP BY c.category_id, c.category_name, o.order_id
) report
GROUP BY category_id, category_name
HAVING AVG(order_revenue) > 5000;

-- 6. Customers with more than two orders
SELECT c.customer_name, COUNT(o.order_id) AS order_count
FROM customers c JOIN orders o ON o.customer_id = c.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 2;

-- 7. Monthly revenue
SELECT DATE_FORMAT(order_date, '%Y-%m') AS month,
       SUM(oi.quantity * oi.unit_price) AS revenue
FROM orders o JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY DATE_FORMAT(order_date, '%Y-%m')
ORDER BY month;

-- 8. Products never ordered
SELECT p.product_id, p.product_name
FROM products p LEFT JOIN order_items oi ON oi.product_id = p.product_id
WHERE oi.product_id IS NULL;

-- 9. Suppliers and products displayed as one item list
SELECT supplier_name AS item_name, 'Supplier' AS item_type FROM suppliers
UNION
SELECT product_name AS item_name, 'Product' AS item_type FROM products;

-- 10. Customers whose total spend exceeds 4000
SELECT c.customer_id, c.customer_name,
       SUM(oi.quantity * oi.unit_price) AS total_spend
FROM customers c JOIN orders o ON o.customer_id = c.customer_id
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY c.customer_id, c.customer_name
HAVING SUM(oi.quantity * oi.unit_price) > 4000
ORDER BY total_spend DESC;
