# Day 26 - Spring Boot Actuator and Externalized Configuration

## Features
- Spring Web and Actuator starters.
- Three external settings in `@ConfigurationProperties(prefix="library")`:
  - `name`
  - `maxLoans`
  - `welcomeMessage`
- `dev` and `prod` profile property files.
- Debug auto-configuration report.

## Run
```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=dev --debug"
```

Then open:
- `http://localhost:8080/library/config`
- `http://localhost:8080/actuator/health`
- `http://localhost:8080/actuator/info`

Production profile:
```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=prod"
```

Auto-configuration report:
```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--debug"
```
