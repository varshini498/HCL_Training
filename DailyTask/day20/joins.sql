USE ecommerce_db;


SELECT c.customer_id,
       c.customer_name,
       o.order_id,
       o.order_date
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
ORDER BY o.order_id;

SELECT c.customer_id,
       c.customer_name
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;


SELECT s.supplier_id,
       s.supplier_name,
       p.product_name
FROM products p
RIGHT JOIN suppliers s
ON p.supplier_id = s.supplier_id
ORDER BY s.supplier_id, p.product_id;

SELECT p.product_id,
       p.product_name,
       s.supplier_id,
       s.supplier_name
FROM products p
LEFT JOIN suppliers s
ON p.supplier_id = s.supplier_id

UNION

SELECT p.product_id,
       p.product_name,
       s.supplier_id,
       s.supplier_name
FROM products p
RIGHT JOIN suppliers s
ON p.supplier_id = s.supplier_id;


SELECT e.employee_name AS employee,
       m.employee_name AS manager
FROM employees e
INNER JOIN employees m
ON e.manager_id = m.employee_id
ORDER BY e.employee_id;

SELECT c.category_name,
       COALESCE(
           SUM(oi.quantity * oi.unit_price), 0
       ) AS total_revenue
FROM categories c
LEFT JOIN products p
ON c.category_id = p.category_id
LEFT JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
ORDER BY total_revenue DESC;


SELECT category_name,
       ROUND(AVG(category_order_value), 2)
       AS average_order_value
FROM (
    SELECT c.category_id,
           c.category_name,
           oi.order_id,
           SUM(oi.quantity * oi.unit_price)
           AS category_order_value
    FROM categories c
    INNER JOIN products p
    ON c.category_id = p.category_id
    INNER JOIN order_items oi
    ON p.product_id = oi.product_id
    GROUP BY c.category_id,
             c.category_name,
             oi.order_id
) AS category_orders
GROUP BY category_id, category_name
HAVING AVG(category_order_value) > 5000
ORDER BY average_order_value DESC;

SELECT c.customer_id,
       c.customer_name,
       COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY total_orders DESC, c.customer_id;


SELECT p.product_id,
       p.product_name,
       SUM(oi.quantity * oi.unit_price)
       AS total_revenue
FROM products p
INNER JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY total_revenue DESC, p.product_id
LIMIT 5;


SELECT c.customer_id,
       c.customer_name,
       COUNT(DISTINCT o.order_id) AS total_orders,
       COALESCE(
           SUM(oi.quantity * oi.unit_price), 0
       ) AS total_spending
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
LEFT JOIN order_items oi
ON o.order_id = oi.order_id
GROUP BY c.customer_id, c.customer_name
ORDER BY total_spending DESC, c.customer_id;


SELECT c.customer_name,
       COUNT(*) AS row_count,
       COUNT(o.order_id) AS actual_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name
ORDER BY c.customer_id;