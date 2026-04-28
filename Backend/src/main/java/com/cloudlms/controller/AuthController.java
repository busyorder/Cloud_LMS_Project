package com.cloudlms.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cloudlms.model.User;
import com.cloudlms.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private AuthService service = new AuthService();

    // 🔹 REGISTER API
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        boolean success = service.register(user);
        if (success) {
            return "SUCCESS";
        } else {
            return "FAILED";
        }
    }

    // 🔹 LOGIN API (JSON BASED)
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return service.login(user.getEmail(), user.getPassword());
    }
}
