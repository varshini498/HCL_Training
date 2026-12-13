package com.hcl.notification;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationSender defaultSender;
    private final NotificationSender smsSender;
    private final NotificationRepository repository;
    private final NotificationFormatter formatter;

    public NotificationService(
            NotificationSender defaultSender,
            @Qualifier("smsSender") NotificationSender smsSender,
            NotificationRepository repository,
            NotificationFormatter formatter) {

        this.defaultSender = defaultSender;
        this.smsSender = smsSender;
        this.repository = repository;
        this.formatter = formatter;
    }

    public void sendDefaultNotification(String message) {

        String formattedMessage = formatter.format(message);

        defaultSender.send(formattedMessage);

        repository.save("EMAIL: " + formattedMessage);
    }

    public void sendSmsNotification(String message) {

        String formattedMessage = formatter.format(message);

        smsSender.send(formattedMessage);

        repository.save("SMS: " + formattedMessage);
    }

    public List<String> getNotificationHistory() {
        return repository.findAll();
    }
}