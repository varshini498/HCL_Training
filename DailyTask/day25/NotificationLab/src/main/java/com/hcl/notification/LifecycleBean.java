package com.hcl.notification;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class LifecycleBean {

    public LifecycleBean() {
        System.out.println("Lifecycle: Constructor called");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("Lifecycle: Bean initialized");
    }

    public void performTask() {
        System.out.println("Lifecycle: Bean is performing a task");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Lifecycle: Bean destroyed");
    }
}