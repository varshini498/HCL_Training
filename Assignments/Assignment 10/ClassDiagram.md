# Class Diagrams

## Before Refactoring

```mermaid
classDiagram
    class BadStudentService {
        -Map database
        +registerStudent(Student student)
    }

    note for BadStudentService "Validation, data storage and email sending"
```

## After Refactoring

```mermaid
classDiagram
    class StudentService {
        +registerStudent(Student student)
    }

    class StudentValidator {
        +validate(Student student)
    }

    class StudentRepository {
        <<interface>>
        +save(Student student)
    }

    class InMemoryStudentRepository {
        +save(Student student)
    }

    class EmailService {
        <<interface>>
        +sendEmail(String email)
    }

    class ConsoleEmailService {
        +sendEmail(String email)
    }

    StudentService --> StudentValidator
    StudentService --> StudentRepository
    StudentService --> EmailService

    StudentRepository <|.. InMemoryStudentRepository
    EmailService <|.. ConsoleEmailService
```

## Strategy Pattern

```mermaid
classDiagram
    class FeeStrategy {
        <<interface>>
        +calculateFee(double baseFee) double
    }

    class RegularFeeStrategy {
        +calculateFee(double baseFee) double
    }

    class ScholarshipFeeStrategy {
        +calculateFee(double baseFee) double
    }

    class FeeService {
        -FeeStrategy strategy
        +calculateFee(double baseFee) double
    }

    FeeStrategy <|.. RegularFeeStrategy
    FeeStrategy <|.. ScholarshipFeeStrategy
    FeeService --> FeeStrategy
```
