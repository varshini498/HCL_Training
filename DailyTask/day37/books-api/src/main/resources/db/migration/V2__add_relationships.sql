ALTER TABLE books
ADD COLUMN author_id BIGINT,
ADD COLUMN available_copies INT NOT NULL DEFAULT 5,
ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

INSERT INTO authors (name)
SELECT DISTINCT b.author
FROM books b
WHERE NOT EXISTS (
    SELECT 1 FROM authors a
    WHERE a.name = b.author
);

UPDATE books b
JOIN authors a ON b.author = a.name
SET b.author_id = a.id;

ALTER TABLE books
MODIFY COLUMN author_id BIGINT NOT NULL,
ADD CONSTRAINT fk_books_author
FOREIGN KEY (author_id) REFERENCES authors(id);

ALTER TABLE books
DROP COLUMN author;