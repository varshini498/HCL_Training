USE ecommerce_db;

SHOW INDEX FROM customers;

SHOW INDEX FROM products;

SHOW INDEX FROM orders;

EXPLAIN
SELECT *
FROM products
WHERE category_id = 1
AND price BETWEEN 500 AND 5000;

CREATE INDEX idx_customer_city
ON customers(city);

CREATE INDEX idx_product_category_price
ON products(category_id, price);

CREATE UNIQUE INDEX idx_supplier_name
ON suppliers(supplier_name);

EXPLAIN
SELECT *
FROM products
WHERE category_id = 1
AND price BETWEEN 500 AND 5000;

SELECT *
FROM products
WHERE category_id = 1
AND price BETWEEN 500 AND 5000;

SHOW INDEX FROM customers;

SHOW INDEX FROM products;

SHOW INDEX FROM suppliers;

EXPLAIN
SELECT *
FROM customers
WHERE city = 'Chennai';

EXPLAIN
SELECT *
FROM suppliers
WHERE supplier_name = 'Tech Solutions';