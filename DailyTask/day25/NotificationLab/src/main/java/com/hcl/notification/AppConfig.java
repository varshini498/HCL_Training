package com.hcl.notification;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Bean;

@Configuration
@ComponentScan("com.hcl.notification")
public class AppConfig {

    @Bean
    public NotificationFormatter notificationFormatter() {
        return new NotificationFormatter();
    }
}