package com.hcl.training;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "library")
public record LibraryProperties(String name, int maxLoans, String welcomeMessage) {
}
