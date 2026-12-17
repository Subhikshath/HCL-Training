package com.hcl.training;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class NotificationDemoRunner implements CommandLineRunner {
    private final NotificationSender defaultSender;
    private final NotificationSender smsSender;
    private final ApplicationContext context;

    @Autowired
    public NotificationDemoRunner(NotificationSender defaultSender,
                                  @Qualifier("smsNotificationSender") NotificationSender smsSender,
                                  ApplicationContext context) {
        this.defaultSender = defaultSender;
        this.smsSender = smsSender;
        this.context = context;
    }

    @Override
    public void run(String... args) {
        defaultSender.send("student@example.com", "Primary Email bean selected");
        smsSender.send("+91-9000000000", "Qualified SMS bean selected");

        NotificationSender firstSingleton = context.getBean(EmailNotificationSender.class);
        NotificationSender secondSingleton = context.getBean(EmailNotificationSender.class);
        NotificationSender firstPrototype = context.getBean(SmsNotificationSender.class);
        NotificationSender secondPrototype = context.getBean(SmsNotificationSender.class);

        System.out.println("Email singleton identity 1: " + System.identityHashCode(firstSingleton));
        System.out.println("Email singleton identity 2: " + System.identityHashCode(secondSingleton));
        System.out.println("Same singleton: " + (firstSingleton == secondSingleton));
        System.out.println("SMS prototype identity 1: " + System.identityHashCode(firstPrototype));
        System.out.println("SMS prototype identity 2: " + System.identityHashCode(secondPrototype));
        System.out.println("Same prototype: " + (firstPrototype == secondPrototype));
    }
}
