package com.hcl.notification;

import org.springframework.stereotype.Component;

@Component
public class SmsSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("SMS Notification: " + message);
    }
}