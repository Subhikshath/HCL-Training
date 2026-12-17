package com.hcl.training;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class SmsNotificationSender implements NotificationSender {
    public SmsNotificationSender() {
        System.out.println("SMS constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println("SMS @PostConstruct: prototype initialized");
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS to " + recipient + ": " + message);
    }
}
