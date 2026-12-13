# Day 25 – Spring Core Concepts

## Objective
Understand Spring IoC, dependency injection, bean configuration, scopes and lifecycle through a NotificationLab application.

## Technologies Used
- Java 21
- Spring Core
- Maven
- VS Code

## Concepts Implemented

| Concept | Implementation |
|---|---|
| IoC Container | AnnotationConfigApplicationContext |
| Dependency Injection | Constructor injection |
| @Component | EmailSender and SmsSender |
| @Service | NotificationService |
| @Repository | NotificationRepository |
| @Configuration | AppConfig |
| @Bean | NotificationFormatter |
| @Primary | Default email notification |
| @Qualifier | SMS notification selection |
| Singleton | Same bean instance |
| Prototype | New bean instance per retrieval |
| @PostConstruct | Bean initialization |
| @PreDestroy | Bean cleanup |

## Features
- Email and SMS notification simulation.
- Automatic dependency injection.
- Notification formatting and history management.
- Singleton and prototype scope demonstration using identity hash codes.
- Bean lifecycle logging.

## Expected Results
- Email is selected as the primary notification sender.
- SMS is selected using @Qualifier.
- Notification history displays both messages.
- Singleton object comparison returns true.
- Prototype object comparison returns false.
- Lifecycle callbacks execute during initialization and container closure.

## Learning Outcome
Understood how Spring manages objects, injects dependencies and controls bean scopes and lifecycle without manual dependency creation.
