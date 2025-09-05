package com.example.userservice.controller;

import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadUsers(@RequestBody List<User> users) {
        try {
            List<User> processedUsers = userService.processBulkUsers(users);
            return ResponseEntity.ok(processedUsers);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Error processing users: " + e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service is healthy");
    }
}
