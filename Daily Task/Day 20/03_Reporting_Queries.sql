
USE ecommerce_reporting;

-- ==========================================
-- QUERY 1: Customers who have never placed orders
-- Concept: LEFT JOIN + IS NULL
-- ==========================================

SELECT
    c.customer_id,
    c.customer_name
FROM customers c
LEFT JOIN orders o
    ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


-- ==========================================
-- QUERY 2: Total revenue per category
-- Concept: JOIN + GROUP BY + SUM()
-- ==========================================

SELECT
    c.category_name,
    SUM(oi.quantity * oi.unit_price) AS total_revenue
FROM categories c
JOIN products p
    ON c.category_id = p.category_id
JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
ORDER BY total_revenue DESC;


-- ==========================================
-- QUERY 3: Categories with average order revenue above 5000
-- Concept: Subquery + GROUP BY + HAVING + AVG()
-- ==========================================

SELECT
    category_name,
    AVG(order_revenue) AS average_order_revenue
FROM (
    SELECT
        c.category_id,
        c.category_name,
        o.order_id,
        SUM(oi.quantity * oi.unit_price) AS order_revenue
    FROM categories c
    JOIN products p
        ON c.category_id = p.category_id
    JOIN order_items oi
        ON p.product_id = oi.product_id
    JOIN orders o
        ON oi.order_id = o.order_id
    GROUP BY
        c.category_id,
        c.category_name,
        o.order_id
) AS category_orders
GROUP BY category_id, category_name
HAVING AVG(order_revenue) > 5000;


-- ==========================================
-- QUERY 4: Employee and manager pairs
-- Concept: SELF JOIN
-- ==========================================

SELECT
    e.employee_name AS employee,
    m.employee_name AS manager
FROM employees e
LEFT JOIN employees m
    ON e.manager_id = m.employee_id;


-- ==========================================
-- QUERY 5: Combine products and suppliers
-- Concept: UNION
-- ==========================================

SELECT
    product_name AS item_name,
    'Product' AS item_type
FROM products

UNION

SELECT
    supplier_name AS item_name,
    'Supplier' AS item_type
FROM suppliers;


-- ==========================================
-- QUERY 6: Total orders per customer
-- Concept: LEFT JOIN + GROUP BY + COUNT()
-- ==========================================

SELECT
    c.customer_name,
    COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY total_orders DESC;


-- ==========================================
-- QUERY 7: Top 5 best-selling products
-- Concept: JOIN + SUM() + GROUP BY + LIMIT
-- ==========================================

SELECT
    p.product_name,
    SUM(oi.quantity) AS total_units_sold
FROM products p
JOIN order_items oi
    ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY total_units_sold DESC
LIMIT 5;


-- ==========================================
-- QUERY 8: Customers who placed more than 2 orders
-- Concept: GROUP BY + HAVING + COUNT()
-- ==========================================

SELECT
    c.customer_name,
    COUNT(o.order_id) AS total_orders
FROM customers c
JOIN orders o
    ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 2;


-- ==========================================
-- QUERY 9: Monthly revenue report
-- Concept: JOIN + GROUP BY + DATE_FORMAT() + SUM()
-- ==========================================

SELECT
    DATE_FORMAT(o.order_date, '%Y-%m') AS order_month,
    SUM(oi.quantity * oi.unit_price) AS monthly_revenue
FROM orders o
JOIN order_items oi
    ON o.order_id = oi.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY order_month;


-- ==========================================
-- QUERY 10: Products that have never been ordered
-- Concept: LEFT JOIN + IS NULL
-- ==========================================

SELECT
    p.product_id,
    p.product_name
FROM products p
LEFT JOIN order_items oi
    ON p.product_id = oi.product_id
WHERE oi.product_id IS NULL;
