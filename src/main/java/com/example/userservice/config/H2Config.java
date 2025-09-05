package com.example.userservice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class H2Config {
    // This empty configuration class can be used to trigger dev-only configurations
    // The H2 web console is automatically configured by Spring Boot
}
