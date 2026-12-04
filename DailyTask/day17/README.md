# Day 17 – Java 9–21 Features and Modern APIs

## Objective

To understand and implement modern Java features through a Shape and Invoice Lab.

## Concepts Covered

- Records
- Compact constructors and validation
- Sealed interfaces and permits
- Pattern matching for instanceof
- Pattern matching switch expressions
- Text blocks
- Local variable type inference using var
- Immutable collection factories
- Modern String methods
- Exception handling

## Implementation

### Shape Area Calculator

A sealed Shape interface permits Circle, Rectangle and Triangle records.

Compact constructors validate the shape dimensions.

An exhaustive pattern-matching switch expression calculates the area of each shape.

### Invoice Email Generator

An Invoice record stores customer details, product details, quantity and unit price.

The total amount is calculated automatically.

A text block generates a formatted invoice email template.

### Immutable Collections

List.of(), Set.of() and Map.of() create unmodifiable collections.

An attempt to modify the list throws UnsupportedOperationException, which is handled without crashing the application.

### Modern String Methods

- strip(): Removes leading and trailing whitespace.
- isBlank(): Checks whether a string is empty or contains only whitespace.
- repeat(): Repeats a string.
- lines(): Processes individual lines of a string.

## Expected Results

| Test | Expected Result |
|---|---|
| Circle area | 78.54 |
| Rectangle area | 24.00 |
| Triangle area | 20.00 |
| Negative radius | Validation exception |
| Invoice total | Rs. 1500.00 |
| Modify immutable list | UnsupportedOperationException |
| Blank input | true |
| Multiline string count | 3 |

## Requirements

Java Development Kit 21 or later.

## Conclusion

Modern Java features reduce boilerplate code, improve readability, restrict unintended modifications and simplify data processing.