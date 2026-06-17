package com.project.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.model.LoginRequest;
import com.project.model.User;
import com.project.repository.UserRepository;
import com.project.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody User user) {
        String message = authService.register(user);

        Map<String, String> response = new HashMap<>();
        response.put("message", message);

        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest loginRequest) {

        User user = authService.login(loginRequest.getEmail(), loginRequest.getPassword());

        Map<String, Object> response = new HashMap<>();

        if (user != null) {
            response.put("message", "Login successful");
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole());
        } else {
            response.put("message", "Invalid email or password");
        }

        return response;
    }

    @GetMapping("/users")
    public Object getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/delete/{id}")
    public Map<String, String> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User deleted successfully");

        return response;
    }
}