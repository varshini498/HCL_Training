CREATE TABLE authors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    author VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    isbn VARCHAR(30) NOT NULL
);

INSERT INTO authors (id, name)
VALUES
    (1, 'James'),
    (2, 'Robert'),
    (3, 'Martin');