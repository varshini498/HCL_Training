USE ecommerce_db;

INSERT INTO customers
(customer_id, customer_name, city, email)
VALUES
(1, 'Test Customer', 'Chennai', 'test@example.com');

INSERT INTO orders
(order_id, customer_id, order_date)
VALUES
(999, 999, '2026-12-09');

INSERT INTO customers
(customer_id, customer_name, city, email)
VALUES
(999, 'Test Customer', 'Chennai', 'ridhu1@example.com');


INSERT INTO customers
(customer_id, customer_name, city, email)
VALUES
(999, NULL, 'Chennai', 'test999@example.com');

INSERT INTO customers
(customer_id, customer_name, city, email)
VALUES
(999, 'Test Customer', 'Chennai', NULL);


INSERT INTO products
(product_id, product_name, category_id, supplier_id, price)
VALUES
(999, 'Invalid Product', 1, 1, -500);

INSERT INTO categories
(category_id, category_name)
VALUES
(999, 'Electronics');

INSERT INTO orders
(order_id, customer_id, order_date, order_status)
VALUES
(999, 1, '2026-12-09', 'Invalid');

INSERT INTO order_items
(order_item_id, order_id, product_id, quantity, unit_price)
VALUES
(999, 101, 1, 0, 50000);


INSERT INTO orders
(order_id, customer_id, order_date, order_status)
VALUES
(999, 1, '2026-12-09', NULL);

START TRANSACTION;

INSERT INTO orders
(order_id, customer_id, order_date)
VALUES
(999, 1, '2026-12-09');

SELECT *
FROM orders
WHERE order_id = 999;

ROLLBACK;
SELECT
    (SELECT COUNT(*) FROM customers) AS customers,
    (SELECT COUNT(*) FROM categories) AS categories,
    (SELECT COUNT(*) FROM products) AS products,
    (SELECT COUNT(*) FROM orders) AS total_orders,
    (SELECT COUNT(*) FROM order_items) AS order_items;