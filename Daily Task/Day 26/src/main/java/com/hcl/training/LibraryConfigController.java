package com.hcl.training;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryConfigController {
    private final LibraryProperties properties;

    public LibraryConfigController(LibraryProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/library/config")
    public Map<String, Object> config() {
        return Map.of(
                "name", properties.name(),
                "maxLoans", properties.maxLoans(),
                "welcomeMessage", properties.welcomeMessage());
    }
}
