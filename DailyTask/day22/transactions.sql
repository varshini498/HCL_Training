USE bank_transaction_db;

SELECT * FROM accounts
WHERE account_id IN (101, 102);

SELECT SUM(balance) AS total_before
FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 102;

INSERT INTO transfer_history
(sender_id, receiver_id, amount)
VALUES (101, 102, 2000);

COMMIT;

SELECT * FROM accounts
WHERE account_id IN (101, 102);

SELECT SUM(balance) AS total_after
FROM accounts;

SELECT * FROM transfer_history;


SELECT * FROM accounts
WHERE account_id = 101;

SELECT SUM(balance) AS total_before_rollback
FROM accounts;

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 101;


SELECT * FROM accounts
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 999;

SELECT ROW_COUNT() AS receiver_rows_updated;

INSERT INTO transfer_history
(sender_id, receiver_id, amount)
VALUES (101, 999, 1000);

ROLLBACK;

SELECT * FROM accounts
WHERE account_id = 101;

SELECT SUM(balance) AS total_after_rollback
FROM accounts;

SELECT * FROM transfer_history;




SELECT * FROM accounts
WHERE account_id IN (101, 102, 103);

START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 102;

INSERT INTO transfer_history
(sender_id, receiver_id, amount)
VALUES (101, 102, 500);

SAVEPOINT first_transfer;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 101;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 103;

INSERT INTO transfer_history
(sender_id, receiver_id, amount)
VALUES (101, 103, 1000);

SELECT * FROM accounts
WHERE account_id IN (101, 102, 103);

ROLLBACK TO SAVEPOINT first_transfer;

SELECT * FROM accounts
WHERE account_id IN (101, 102, 103);

RELEASE SAVEPOINT first_transfer;

COMMIT;

SELECT * FROM accounts;

SELECT SUM(balance) AS total_bank_balance
FROM accounts;

SELECT * FROM transfer_history;





SELECT @@autocommit AS autocommit_status;

SET autocommit = 0;

SELECT @@autocommit AS autocommit_status;

SELECT * FROM accounts
WHERE account_id = 104;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 104;

SELECT * FROM accounts
WHERE account_id = 104;

ROLLBACK;

SELECT * FROM accounts
WHERE account_id = 104;

SET autocommit = 1;

SELECT @@autocommit AS autocommit_status;

SELECT SUM(balance) AS total_bank_balance
FROM accounts;


SELECT @@transaction_isolation
AS current_isolation_level;
SET SESSION TRANSACTION ISOLATION LEVEL
READ UNCOMMITTED;

SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL
READ COMMITTED;

SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL
REPEATABLE READ;

SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL
SERIALIZABLE;

SELECT @@transaction_isolation;

SET SESSION TRANSACTION ISOLATION LEVEL
REPEATABLE READ;

SELECT @@transaction_isolation
AS restored_isolation_level;

SELECT * FROM accounts;

SELECT SUM(balance) AS total_bank_balance
FROM accounts;

SELECT * FROM transfer_history;

SELECT COUNT(*) AS successful_transfers
FROM transfer_history;