package com.hcl.notification;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            System.out.println("\n=== NOTIFICATION LAB ===");

            NotificationService service =
                    context.getBean(NotificationService.class);

            System.out.println("\n--- Primary Bean ---");

            service.sendDefaultNotification(
                    "Welcome to HCL Training!");


            System.out.println("\n--- Qualifier Bean ---");

            service.sendSmsNotification(
                    "Your assessment is scheduled.");


            System.out.println("\n--- Notification History ---");

            service.getNotificationHistory()
                    .forEach(System.out::println);

            System.out.println("\n--- Singleton Scope ---");

            SingletonBean singleton1 =
                    context.getBean(SingletonBean.class);

            SingletonBean singleton2 =
                    context.getBean(SingletonBean.class);

            System.out.println("Singleton 1: " +
                    System.identityHashCode(singleton1));

            System.out.println("Singleton 2: " +
                    System.identityHashCode(singleton2));

            System.out.println("Same object: " +
                    (singleton1 == singleton2));


            System.out.println("\n--- Prototype Scope ---");

            PrototypeBean prototype1 =
                    context.getBean(PrototypeBean.class);

            PrototypeBean prototype2 =
                    context.getBean(PrototypeBean.class);

            System.out.println("Prototype 1: " +
                    System.identityHashCode(prototype1));

            System.out.println("Prototype 2: " +
                    System.identityHashCode(prototype2));

            System.out.println("Same object: " +
                    (prototype1 == prototype2));

            System.out.println("\n--- Bean Lifecycle ---");

            LifecycleBean lifecycleBean =
                    context.getBean(LifecycleBean.class);

            lifecycleBean.performTask();

            System.out.println("\nClosing Spring container...");
        }

        System.out.println("Application completed.");
    }
}