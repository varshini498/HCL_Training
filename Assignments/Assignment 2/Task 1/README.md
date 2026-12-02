# Assignment 2 - Task 1

## Title
Student Performance Analysis Using Streams

## Objective
To calculate the number of passed students, highest mark and average mark using the Java Streams API.

## Concepts Used
- ArrayList
- Streams API
- Lambda expressions
- Method references
- Intermediate operations
- Terminal operations
- Optional default values

## Implementation
Ten Student objects are stored in an ArrayList.

The filter() operation selects students who scored 50 or above, and count() calculates the number of passed students.

The mapToInt() operation extracts student marks. The max() and average() operations calculate the highest and average marks respectively.

The orElse() method provides a default value when the collection is empty.


## Expected Result
- Total Students: 10
- Passed Students: 6
- Failed Students: 4
- Highest Mark: 100
- Average Mark: 59.90

## Conclusion
This task demonstrates how the Java Streams API simplifies filtering, aggregation and collection processing without explicit loops.