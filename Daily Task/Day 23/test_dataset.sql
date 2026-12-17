DROP DATABASE IF EXISTS stream_sql_test;
CREATE DATABASE stream_sql_test;
USE stream_sql_test;

CREATE TABLE customers (customer_id INT PRIMARY KEY, customer_name VARCHAR(100));
CREATE TABLE categories (category_id INT PRIMARY KEY, category_name VARCHAR(100));
CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category_id INT
);
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    status VARCHAR(20)
);
CREATE TABLE order_items (
    order_id INT,
    product_id INT,
    quantity INT,
    unit_price DECIMAL(10,2)
);

INSERT INTO customers VALUES
(1, 'Asha'), (2, 'Bala'), (3, 'Charan');

INSERT INTO categories VALUES
(1, 'Books'), (2, 'Electronics');

INSERT INTO products VALUES
(101, 'Java Text', 1),
(102, 'USB Cable', 2);

INSERT INTO orders VALUES
(1001, 1, '2026-03-05', 'COMPLETED'),
(1002, 1, '2026-03-10', 'COMPLETED'),
(1003, 2, '2026-03-12', 'CANCELLED'),
(1004, 3, '2026-03-15', 'COMPLETED');

INSERT INTO order_items VALUES
(1001, 101, 2, 40.00),
(1002, 102, 1, 30.00),
(1003, 101, 10, 40.00),
(1004, 101, 1, 25.00);
