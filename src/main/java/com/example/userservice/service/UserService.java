package com.example.userservice.service;

import com.example.userservice.entity.User;
import com.example.userservice.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private DownstreamService downstreamService;
    
    public List<User> processBulkUsers(List<User> users) {
        logger.info("Processing {} users", users.size());
        
        return users.stream()
                .peek(user -> logger.debug("Validating user: {}", user.getEmail()))
                .filter(user -> user.getAge() != null && user.getAge() >= 18)
                .filter(user -> user.getEmail() != null && user.getEmail().contains("@"))
                .filter(user -> !userRepository.existsByEmail(user.getEmail()))
                .map(user -> {
                    try {
                        String result = downstreamService.processUser(user);
                        logger.info("Downstream result: {}", result);
                        User savedUser = userRepository.save(user);
                        logger.info("Saved user: {}", savedUser.getEmail());
                        return savedUser;
                    } catch (Exception e) {
                        logger.error("Error processing user {}: {}", user.getEmail(), e.getMessage());
                        throw new RuntimeException("Failed to process user: " + user.getEmail());
                    }
                })
                .collect(Collectors.toList());
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
