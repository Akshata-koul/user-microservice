package com.example.userservice.service;

import com.example.userservice.entity.User;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DownstreamService {
    
    private static final Logger logger = LoggerFactory.getLogger(DownstreamService.class);
    
    @CircuitBreaker(name = "downstreamService", fallbackMethod = "fallbackProcess")
    public String processUser(User user) {
        // Simulate downstream service call with 30% failure rate for testing
        if (Math.random() < 0.3) {
            logger.error("Downstream service failed for user: {}", user.getEmail());
            throw new RuntimeException("Downstream service unavailable");
        }
        
        logger.info("Successfully processed user: {}", user.getEmail());
        return "Processed: " + user.getName() + " (" + user.getEmail() + ")";
    }
    
    public String fallbackProcess(User user, Throwable t) {
        logger.warn("Using fallback for user: {}, Error: {}", user.getEmail(), t.getMessage());
        return "Fallback processing for: " + user.getName();
    }
}
