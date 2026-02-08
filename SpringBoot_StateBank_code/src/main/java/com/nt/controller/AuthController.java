package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Customer;
import com.nt.service.AuthService;

@RestController
@RequestMapping("/statebank")
public class AuthController {

    @Autowired
    private AuthService authService;

    // 🔑 Customer Login → returns JWT token
    @PostMapping("/login")
    public String login(@RequestBody Customer customer) {
        return authService.login(customer);
    }

    // 🔍 Token Validation → checks authenticity
    @GetMapping("/validate")
    public String validate(@RequestParam String token) {
        return authService.validateToken(token);
    }
}
