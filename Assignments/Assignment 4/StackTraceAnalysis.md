# Task 5 – Stack Trace Analysis

## Problem Statement

Create a Java program that generates an exception, inspect its stack trace, identify the root cause and correct the error.

## Exception Type

ArrayIndexOutOfBoundsException

## Root Cause

The program attempted to access index 5 of an array containing only three elements. The valid array indices are 0, 1 and 2.

## Source of the Exception

- File: StackTraceDemo.java
- Method: processMarks()
- Calling method: main()

## Debugging Approach

1. Inspect the exception message.
2. Identify the source method from the stack trace.
3. Check the array length.
4. Compare the requested index with the valid index range.
5. Correct the invalid array access.

## Before Correction

`System.out.println(marks[5]);`

Result: ArrayIndexOutOfBoundsException.

## After Correction

`System.out.println(marks[2]);`

Result: 78.

## Learning Reflection

I learned how to interpret Java stack traces, identify runtime exceptions, locate their source and correct invalid array access. Stack trace analysis helps developers identify and resolve runtime errors efficiently.