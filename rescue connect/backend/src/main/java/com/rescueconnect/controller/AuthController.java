package com.rescueconnect.backend.controller;

import com.rescueconnect.backend.model.User;
import com.rescueconnect.backend.service.SimpleAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private SimpleAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        boolean success = authService.login(user.getUsername(), user.getPassword());

        if (success) {
            return ResponseEntity.ok("Login Successful");
        } else {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }
}
