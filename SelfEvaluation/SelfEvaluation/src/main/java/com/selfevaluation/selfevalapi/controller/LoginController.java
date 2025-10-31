package com.selfevaluation.selfevalapi.controller;

import com.selfevaluation.selfevalapi.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // frontend থেকে access করার জন্য
public class LoginController {

    // Example static user list (DB নাই, future-e DB দিয়ে করো)
    private final Map<String, String> userStore = new HashMap<>();

    public LoginController() {
        userStore.put("asha", "1234");
        userStore.put("admin", "adminpass");
    }

    @PostMapping("/login")
    public boolean login(@RequestBody User user) {
        String storedPassword = userStore.get(user.getUsername());
        return storedPassword != null && storedPassword.equals(user.getPassword());
    }
}
