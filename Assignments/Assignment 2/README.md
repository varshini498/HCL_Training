# Assignment 2 – Modern Java (8–21)

## Objective
To implement student performance analysis, safe student search and formatted report generation using modern Java features.

## Functional Interfaces
Functional interfaces contain exactly one abstract method and support lambda expressions.

Predicate evaluates a condition and returns a boolean value. Function transforms an input into an output. Consumer accepts an input without returning a value. Supplier provides a value without accepting input.

In the student management program, Predicate is used to check passing marks, Function converts student objects into display strings, and Consumer prints the results.

## Stream Operations
The Streams API processes collection data without requiring explicit loops.

The filter() operation selects students who scored 50 or above. The count() operation calculates the number of passed students. The mapToInt() operation extracts student marks, while max() and average() calculate the highest and average marks.

Intermediate operations are lazy, whereas terminal operations trigger stream execution.

## Optional
Optional handles missing student search results. The findFirst() method returns an Optional, and ifPresentOrElse() handles both successful and unsuccessful searches.

## Modern Java Features
Text blocks generate readable multiline reports. Switch expressions assign grades based on marks without requiring traditional break statements.

## Conclusion
Modern Java features improve readability, reduce repetitive code and simplify collection processing, missing-value handling and report generation.