package com.meditrack.controller;


import com.meditrack.Entity.User;
import com.meditrack.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // allow frontend
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    // Get all users (optional)
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // REGISTER
    @PostMapping("/register")
    public Map<String, String> registerUser(@RequestBody User user) {
        userService.saveUser(user);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");
        return response;
    }

    // LOGIN
    @PostMapping("/login")
    public Map<String, Object> loginUser(@RequestBody User user) {
        User existingUser = userService.getUserByEmail(user.getEmail());
        Map<String, Object> response = new HashMap<>();
        if (existingUser != null && existingUser.getPassword().equals(user.getPassword())) {
            response.put("message", "Login successful");
            response.put("user", existingUser);
            return response;
        } else {
            response.put("message", "Invalid email or password");
            return response;
        }
    }
}
