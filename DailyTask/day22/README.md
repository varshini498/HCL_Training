# Day 22 - Transactions

## Objective

To understand database transactions, ACID properties,
isolation levels and concurrency control using MySQL.

## Concepts Covered

- START TRANSACTION
- COMMIT and ROLLBACK
- SAVEPOINT
- Autocommit
- ACID properties
- Lost update problem
- SELECT FOR UPDATE
- Row-level locking
- Transaction isolation levels
- Dirty, non-repeatable and phantom reads

## Implementation

Created a bank database with accounts and
transfer history tables.

Performed successful bank transfers using COMMIT.

Demonstrated failed transactions using ROLLBACK.

Implemented partial rollback using SAVEPOINT.

Demonstrated the lost update problem using
two independent MySQL sessions.

Resolved the lost update problem using
SELECT FOR UPDATE and row-level locking.

Explored different transaction isolation levels.

## Files

- schema.sql - Database and table creation
- seed.sql - Sample bank accounts
- transactions.sql - Transaction demonstrations
- session1.sql - First concurrent session
- session2.sql - Second concurrent session
- Output.txt - Execution and verification results

## Learning Outcome

Learned to maintain data consistency, handle
transaction failures and prevent lost updates
using database locking mechanisms.