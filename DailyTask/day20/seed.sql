USE ecommerce_db;

INSERT INTO customers VALUES
(1, 'Ridhu', 'Coimbatore'),
(2, 'Meena', 'Chennai'),
(3, 'Adharsh', 'Bangalore'),
(4, 'Priya', 'Madurai'),
(5, 'Arun', 'Salem'),
(6, 'Divya', 'Erode'),
(7, 'Karthik', 'Chennai'),
(8, 'Sneha', 'Coimbatore');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Home Appliances'),
(4, 'Books'),
(5, 'Sports');

INSERT INTO suppliers VALUES
(1, 'Tech Solutions'),
(2, 'Fashion Hub'),
(3, 'Home Essentials'),
(4, 'Book World'),
(5, 'Global Traders');

INSERT INTO products VALUES
(1, 'Laptop', 1, 1, 50000),
(2, 'Mouse', 1, 1, 500),
(3, 'Keyboard', 1, 1, 1500),
(4, 'Shirt', 2, 2, 1000),
(5, 'Jeans', 2, 2, 2000),
(6, 'Mixer', 3, 3, 3500),
(7, 'Fan', 3, 3, 2500),
(8, 'Java Programming', 4, 4, 800),
(9, 'SQL Fundamentals', 4, 4, 600),
(10, 'Headphones', 1, NULL, 2000),
(11, 'Jacket', 2, NULL, 3000),
(12, 'Cricket Bat', 5, NULL, 1800);

INSERT INTO orders VALUES
(101, 1, '2026-12-01'),
(102, 2, '2026-12-01'),
(103, 3, '2026-12-02'),
(104, 1, '2026-12-03'),
(105, 4, '2026-12-03'),
(106, 5, '2026-12-04'),
(107, 2, '2026-12-04'),
(108, 3, '2026-12-05'),
(109, 6, '2026-12-06'),
(110, 4, '2026-12-07');

INSERT INTO order_items VALUES
(1, 101, 1, 1, 50000),
(2, 101, 2, 2, 500),
(3, 102, 4, 2, 1000),
(4, 102, 5, 1, 2000),
(5, 103, 6, 1, 3500),
(6, 103, 7, 2, 2500),
(7, 104, 3, 1, 1500),
(8, 104, 10, 1, 2000),
(9, 105, 8, 2, 800),
(10, 105, 9, 1, 600),
(11, 106, 5, 2, 2000),
(12, 106, 11, 1, 3000),
(13, 107, 2, 3, 500),
(14, 107, 3, 1, 1500),
(15, 108, 6, 2, 3500),
(16, 108, 7, 1, 2500),
(17, 109, 8, 1, 800),
(18, 109, 9, 2, 600),
(19, 110, 4, 3, 1000),
(20, 110, 5, 1, 2000);

INSERT INTO employees VALUES
(1, 'Ravi', NULL);

INSERT INTO employees VALUES
(2, 'Kumar', 1),
(3, 'Lakshmi', 1);

INSERT INTO employees VALUES
(4, 'Varshini', 2),
(5, 'Anitha', 2),
(6, 'Vijay', 3),
(7, 'Swetha', 3),
(8, 'Manoj', 3);

COMMIT;