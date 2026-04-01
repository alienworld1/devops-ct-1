package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class LoginValidator {

    public boolean isValid(LoginRequest req) {
        if (req == null) return false;
        String u = req.getUsername();
        String p = req.getPassword();
        if (u == null || u.isBlank() || p == null || p.isBlank()) return false;
        return "user".equals(u) && "password".equals(p);
    }
}
