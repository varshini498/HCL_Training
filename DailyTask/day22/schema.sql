CREATE DATABASE IF NOT EXISTS bank_transaction_db;

USE bank_transaction_db;

CREATE TABLE IF NOT EXISTS accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(100) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0,

    CONSTRAINT chk_balance
    CHECK (balance >= 0)

) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS transfer_history (
    transfer_id INT AUTO_INCREMENT PRIMARY KEY,
    sender_id INT NOT NULL,
    receiver_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    transfer_date DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_sender
    FOREIGN KEY (sender_id)
    REFERENCES accounts(account_id),

    CONSTRAINT fk_receiver
    FOREIGN KEY (receiver_id)
    REFERENCES accounts(account_id),

    CONSTRAINT chk_transfer_amount
    CHECK (amount > 0),

    CONSTRAINT chk_different_accounts
    CHECK (sender_id <> receiver_id)

) ENGINE=InnoDB;

SHOW TABLES;

DESCRIBE accounts;

DESCRIBE transfer_history;