# Design Rationale

## 1. Single Responsibility Principle

The original BadStudentService class performs student validation, data storage and email sending. This violates the Single Responsibility Principle because the class has multiple reasons to change.

The class was refactored into:

- StudentValidator – Handles validation.
- InMemoryStudentRepository – Handles data storage.
- ConsoleEmailService – Handles email simulation.
- StudentService – Coordinates student registration.

This improves readability, maintainability and testability.

## 2. Strategy Pattern

The FeeStrategy interface defines a common fee calculation method.

Two interchangeable implementations are provided:

- RegularFeeStrategy – Returns the full fee.
- ScholarshipFeeStrategy – Applies a 20% discount.

New fee calculation strategies can be introduced without modifying FeeService. This also demonstrates the Open/Closed Principle.

## 3. Dependency Inversion and Constructor Injection

StudentService receives StudentRepository and EmailService through its constructor.

FeeService receives FeeStrategy through its constructor.

These services depend on abstractions instead of directly creating concrete implementations. This reduces coupling and improves flexibility.

## 4. Design Pattern Use Cases

| Pattern | Appropriate Use Case |
|---|---|
| Factory | Create different notification objects such as email and SMS based on notification type. |
| Adapter | Integrate an external payment gateway with an existing payment interface. |
| Repository | Separate student data access from business logic. |
| Builder | Construct a student profile containing multiple optional fields. |

The Repository pattern is demonstrated in this application. Factory, Adapter and Builder are identified as appropriate use cases.

## 5. Disadvantages of Unnecessary Design Patterns

Introducing design patterns without a genuine requirement can:

- Increase the number of classes and interfaces.
- Introduce unnecessary abstraction.
- Make simple logic difficult to understand.
- Increase development and maintenance effort.

Design patterns should solve actual design problems rather than be introduced unnecessarily.

## Conclusion

The refactored application demonstrates separation of responsibilities, loose coupling, constructor injection and interchangeable algorithms. The design is easier to maintain and extend.