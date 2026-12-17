package com.hcl.training;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotificationSender implements NotificationSender {
    public EmailNotificationSender() {
        System.out.println("Email constructor called");
    }

    @PostConstruct
    public void init() {
        System.out.println("Email @PostConstruct: bean initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Email @PreDestroy: bean destroyed");
    }

    @Override
    public void send(String recipient, String message) {
        System.out.println("EMAIL to " + recipient + ": " + message);
    }
}
