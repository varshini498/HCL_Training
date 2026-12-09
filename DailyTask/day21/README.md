# Day 21 - Views, Indexing and Constraints

## Objective

To understand database constraints, indexing,
cascading operations and SQL views using MySQL.

## Concepts Covered

- PRIMARY KEY and FOREIGN KEY
- UNIQUE, CHECK, NOT NULL and DEFAULT
- ON DELETE CASCADE
- ON DELETE SET NULL
- ON DELETE RESTRICT
- B-tree, composite and unique indexes
- EXPLAIN
- Reporting and security views

## Implementation

Extended the Day 20 e-commerce database with
additional constraints and indexes.

Tested constraints using invalid INSERT statements.

Demonstrated cascading delete operations using
separate test tables.

Compared query execution plans using EXPLAIN.

Created category sales, customer order and
customer public views.

## Files

- constraints.sql - Database constraints
- constraint_tests.sql - Constraint violation tests
- cascading.sql - Cascading delete operations
- indexes.sql - Index creation and EXPLAIN
- views.sql - SQL views
- Output.txt - Execution results

## Learning Outcome

Learned to maintain data integrity, understand query
execution plans and simplify reporting using views.