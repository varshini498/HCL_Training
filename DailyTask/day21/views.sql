USE ecommerce_db;

CREATE OR REPLACE VIEW category_sales_report AS
SELECT
    c.category_id,
    c.category_name,
    COUNT(DISTINCT p.product_id) AS total_products,
    COUNT(DISTINCT oi.order_id) AS total_orders,
    COALESCE(SUM(oi.quantity), 0) AS units_sold,
    COALESCE(SUM(oi.quantity * oi.unit_price), 0)
        AS total_revenue
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
LEFT JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

SELECT *
FROM category_sales_report
ORDER BY total_revenue DESC;

SELECT *
FROM category_sales_report
WHERE total_revenue > 10000;


CREATE OR REPLACE VIEW customer_order_report AS
SELECT
    c.customer_id,
    c.customer_name,
    COUNT(DISTINCT o.order_id) AS total_orders,
    COALESCE(SUM(oi.quantity * oi.unit_price), 0)
        AS total_spending
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
LEFT JOIN order_items oi
ON o.order_id = oi.order_id
GROUP BY c.customer_id, c.customer_name;

SELECT *
FROM customer_order_report
ORDER BY total_spending DESC;

CREATE OR REPLACE VIEW customer_public_view AS
SELECT
    customer_id,
    customer_name,
    city
FROM customers;

SELECT * FROM customer_public_view;

SHOW FULL TABLES
WHERE Table_type = 'VIEW';

SHOW CREATE VIEW category_sales_report;