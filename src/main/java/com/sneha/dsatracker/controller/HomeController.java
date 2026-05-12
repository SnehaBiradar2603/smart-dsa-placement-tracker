package com.sneha.dsatracker.controller;

import com.sneha.dsatracker.dto.LoginRequest;
import com.sneha.dsatracker.dto.RegisterRequest;
import com.sneha.dsatracker.entity.User;
import com.sneha.dsatracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class HomeController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "Smart DSA Tracker Running Successfully";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @RequestBody RegisterRequest request
    ) {

        User user = userService.registerUser(request);

        if (user == null) {
            return "Email already registered";
        }

        return "User Registered Successfully";
    }
    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest request) {

        return userService.loginUser(request);
    }
}