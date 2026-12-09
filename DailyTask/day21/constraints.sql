USE ecommerce_db;
ALTER TABLE customers
MODIFY customer_name VARCHAR(100) NOT NULL;

ALTER TABLE customers
ADD COLUMN email VARCHAR(150);

UPDATE customers
SET email = CONCAT(
    LOWER(customer_name),
    customer_id,
    '@example.com'
)
WHERE customer_id BETWEEN 1 AND 8;


ALTER TABLE customers
MODIFY email VARCHAR(150) NOT NULL;

ALTER TABLE customers
ADD CONSTRAINT uq_customer_email
UNIQUE (email);

ALTER TABLE products
ADD CONSTRAINT chk_product_price
CHECK (price > 0);

ALTER TABLE categories
ADD CONSTRAINT uq_category_name
UNIQUE (category_name);

ALTER TABLE orders
ADD COLUMN order_status VARCHAR(20)
NOT NULL DEFAULT 'Pending';


ALTER TABLE orders
ADD CONSTRAINT chk_order_status
CHECK (
    order_status IN (
        'Pending',
        'Completed',
        'Cancelled'
    )
);


SHOW CREATE TABLE customers;

SHOW CREATE TABLE products;

SHOW CREATE TABLE categories;

SHOW CREATE TABLE orders;

SHOW CREATE TABLE order_items;

SELECT * FROM customers;

SELECT * FROM orders;