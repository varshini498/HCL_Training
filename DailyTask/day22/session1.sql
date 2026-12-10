USE bank_transaction_db;

SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;

START TRANSACTION;

SELECT balance INTO @old_balance_a
FROM accounts
WHERE account_id = 105;

SELECT @old_balance_a AS original_balance;

UPDATE accounts
SET balance = @old_balance_a - 2000
WHERE account_id = 105;

COMMIT;

SELECT * FROM accounts
WHERE account_id = 105;



START TRANSACTION;

SELECT balance INTO @locked_balance_a
FROM accounts
WHERE account_id = 105
FOR UPDATE;

SELECT @locked_balance_a AS locked_balance;

UPDATE accounts
SET balance = @locked_balance_a - 2000
WHERE account_id = 105;

COMMIT;

SELECT * FROM accounts
WHERE account_id = 105;