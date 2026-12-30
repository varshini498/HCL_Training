package com.hcl.order;

public interface NotificationSender {

    void sendConfirmation(Order order);
}