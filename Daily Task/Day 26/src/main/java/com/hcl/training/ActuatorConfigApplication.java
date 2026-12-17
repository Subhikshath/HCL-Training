package com.hcl.training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ActuatorConfigApplication {
    public static void main(String[] args) {
        SpringApplication.run(ActuatorConfigApplication.class, args);
    }
}
