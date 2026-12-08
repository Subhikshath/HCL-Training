
USE ecommerce_reporting;

-- 1. Insert customers
INSERT INTO customers VALUES
(1, 'Arun', 'arun@gmail.com'),
(2, 'Bala', 'bala@gmail.com'),
(3, 'Charan', 'charan@gmail.com'),
(4, 'Divya', 'divya@gmail.com'),
(5, 'Ezhil', 'ezhil@gmail.com'),
(6, 'Farah', 'farah@gmail.com');

-- 2. Insert categories
INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books'),
(4, 'Furniture');

-- 3. Insert suppliers
INSERT INTO suppliers VALUES
(1, 'TechWorld'),
(2, 'FashionHub'),
(3, 'BookMart');

-- 4. Insert products
INSERT INTO products VALUES
(1, 'Laptop', 1, 1),
(2, 'Mobile Phone', 1, 1),
(3, 'Headphones', 1, 1),
(4, 'T-Shirt', 2, 2),
(5, 'Jeans', 2, 2),
(6, 'SQL Book', 3, 3),
(7, 'Java Book', 3, 3),
(8, 'Office Chair', 4, 1);

-- 5. Insert orders
INSERT INTO orders VALUES
(101, 1, '2026-01-10'),
(102, 1, '2026-02-15'),
(103, 1, '2026-03-05'),
(104, 2, '2026-01-20'),
(105, 2, '2026-03-12'),
(106, 3, '2026-02-08'),
(107, 4, '2026-04-18'),
(108, 5, '2026-04-22');

-- 6. Insert order items
INSERT INTO order_items VALUES
(1, 101, 1, 1, 60000),
(2, 101, 3, 2, 2000),
(3, 102, 2, 1, 25000),
(4, 103, 1, 1, 60000),
(5, 104, 4, 3, 800),
(6, 104, 5, 1, 1500),
(7, 105, 6, 2, 500),
(8, 106, 7, 1, 700),
(9, 107, 8, 2, 5000),
(10, 108, 3, 1, 2000);

-- 7. Insert employees
INSERT INTO employees VALUES
(1, 'Karthik', NULL),
(2, 'Priya', 1),
(3, 'Rahul', 1),
(4, 'Sneha', 2),
(5, 'Vijay', 2);

-- Verify inserted records
SELECT * FROM customers;
SELECT * FROM categories;
SELECT * FROM suppliers;
SELECT * FROM products;
SELECT * FROM orders;
SELECT * FROM order_items;
SELECT * FROM employees;
