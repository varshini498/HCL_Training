# Assignment 4 – Maven, IDE and Debugging

## Objective

To understand Maven project structure, dependency management, unit testing, IDE debugging and stack trace analysis.

## Tools and Technologies

- Java 21
- Apache Maven
- Apache Commons Math
- JUnit 5
- VS Code

## Tasks

### Task 1 – Maven Project

Created a Student Grade Calculator using the standard Maven directory structure and pom.xml.

### Task 2 – External Dependency

Used Apache Commons Math to calculate total, average, highest and lowest marks. Used JUnit for unit testing.

### Task 3 – Maven Lifecycle

Executed Maven compile, test and package phases.

### Task 4 – IDE Debugging

Identified a logical error using breakpoints and variable inspection. Corrected the order of grade conditions.

- Before correction: Grade B
- After correction: Grade A

### Task 5 – Stack Trace Analysis

Identified an ArrayIndexOutOfBoundsException caused by accessing index 5 in an array of length 3. Corrected it by accessing index 2.

## Commands to Run

```bash
mvn compile
mvn exec:java
mvn test
mvn package
```

## Learning Outcome

Learned Maven dependency management, automated testing, debugging logical errors and analyzing runtime exceptions.

## Status

Assignment 4 completed successfully.
