USE ecommerce_db;

CREATE TABLE demo_customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE demo_orders (
    order_id INT PRIMARY KEY,
    customer_id INT NOT NULL,

    CONSTRAINT fk_demo_orders
    FOREIGN KEY (customer_id)
    REFERENCES demo_customers(customer_id)
    ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE demo_feedback (
    feedback_id INT PRIMARY KEY,
    customer_id INT,
    comments VARCHAR(200),

    CONSTRAINT fk_demo_feedback
    FOREIGN KEY (customer_id)
    REFERENCES demo_customers(customer_id)
    ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE demo_payments (
    payment_id INT PRIMARY KEY,
    customer_id INT NOT NULL,
    amount DECIMAL(10,2),

    CONSTRAINT fk_demo_payments
    FOREIGN KEY (customer_id)
    REFERENCES demo_customers(customer_id)
    ON DELETE RESTRICT
) ENGINE=InnoDB;

INSERT INTO demo_customers VALUES
(1, 'Ridhu'),
(2, 'Meena'),
(3, 'Adharsh');


INSERT INTO demo_orders VALUES
(101, 1),
(102, 1);

INSERT INTO demo_feedback VALUES
(201, 2, 'Good service');

INSERT INTO demo_payments VALUES
(301, 3, 5000);

COMMIT;

SELECT * FROM demo_customers;
SELECT * FROM demo_orders;
SELECT * FROM demo_feedback;
SELECT * FROM demo_payments;

START TRANSACTION;

DELETE FROM demo_customers
WHERE customer_id = 1;

SELECT * FROM demo_customers;
SELECT * FROM demo_orders;

ROLLBACK;

START TRANSACTION;

DELETE FROM demo_customers
WHERE customer_id = 2;

SELECT * FROM demo_customers;
SELECT * FROM demo_feedback;

ROLLBACK;

DELETE FROM demo_customers
WHERE customer_id = 3;

SELECT * FROM demo_customers;
SELECT * FROM demo_orders;
SELECT * FROM demo_feedback;
SELECT * FROM demo_payments;