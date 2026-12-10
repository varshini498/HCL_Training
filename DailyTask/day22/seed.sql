USE bank_transaction_db;
INSERT INTO accounts
(account_id, account_holder, balance)
VALUES
(101, 'Ridhu', 10000),
(102, 'Meena', 5000),
(103, 'Adharsh', 8000),
(104, 'Priya', 12000),
(105, 'Varshini', 15000);

COMMIT;

SELECT * FROM accounts;

SELECT SUM(balance) AS total_bank_balance
FROM accounts;

SELECT * FROM transfer_history;