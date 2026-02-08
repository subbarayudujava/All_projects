package com.nt.service;


import org.springframework.stereotype.Service;
import com.nt.jwtutil.JwtUtil;
import com.nt.model.Customer;

@Service
public class AuthService {

    // Simple fake validation (Normally from DB)
    public String login(Customer customer) {
        if ("subbu".equals(customer.getUsername()) && "1234".equals(customer.getPassword())) {
            // Generate Token
            return JwtUtil.generateToken(customer.getUsername());
        } else {
            return "Invalid Credentials! Access Denied.";
        }
    }

    // Validate given token
    public String validateToken(String token) {
        boolean valid = JwtUtil.validateToken(token);
        if (valid) {
            String username = JwtUtil.extractUsername(token);
            return "✅ Token Valid. Welcome " + username + " to State Bank Portal!";
        } else {
            return "❌ Invalid or Expired Token!";
        }
    }
}
