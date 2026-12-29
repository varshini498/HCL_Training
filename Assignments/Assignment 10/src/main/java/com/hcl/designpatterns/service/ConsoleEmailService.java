package com.hcl.designpatterns.service;

public class ConsoleEmailService implements EmailService {

    @Override
    public void sendEmail(String email) {

        System.out.println(
                "Confirmation email simulated for: " + email);
    }
}