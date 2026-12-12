package com.wellness.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
            "application", "Mental Wellness Check-In API",
            "status", "Running",
            "version", "1.0.0",
            "health", "/actuator/health",
            "description", "Spring Boot REST API deployed on Render"
        );
    }
}
