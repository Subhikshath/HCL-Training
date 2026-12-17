# Day 25 - Notification Lab

## Features
- `NotificationSender` interface.
- `EmailNotificationSender` and `SmsNotificationSender` implementations.
- Constructor injection.
- `@Primary` selects Email as the default.
- `@Qualifier("smsNotificationSender")` selects SMS explicitly.
- Bean lifecycle logging through constructor, `@PostConstruct`, and `@PreDestroy`.
- Singleton and prototype scope demonstration using identity hash codes.

## Run
```powershell
mvn spring-boot:run
```

The startup output shows constructor/lifecycle messages and the identity hash-code comparison.

## Source Layout
- `NotificationApplication.java`
- `NotificationSender.java`
- `EmailNotificationSender.java`
- `SmsNotificationSender.java`
- `NotificationDemoRunner.java`
