package com.example.backend.controller;

import com.example.backend.dto.LoginRequest;
import com.example.backend.dto.RegisterRequest;
import com.example.backend.model.User;
import com.example.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class AuthController {

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public AuthController(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    // Errors are returned with HTTP 200 and {"error": "..."} to match the existing frontend contract.
    @PostMapping("/login")
    public Object login(@RequestBody LoginRequest req) {
        User user = req.getEmail() == null ? null : users.findFirstByEmail(req.getEmail()).orElse(null);
        if (user == null) {
            return Map.of("error", "No User Exists");
        }
        if (req.getPassword() == null || !encoder.matches(req.getPassword(), user.getPassword())) {
            return Map.of("error", "Email or Password is Incorrect");
        }
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("name", user.getName());
        body.put("email", user.getEmail());
        body.put("wishlist", user.getWishlist().stream().map(Object::toString).toList());
        body.put("bookedlist", user.getBookedlist().stream().map(Object::toString).toList());
        return body;
    }

    @PostMapping("/register")
    public Object register(@RequestBody RegisterRequest req) {
        if (users.findFirstByEmail(req.getEmail()).isPresent()) {
            return Map.of("error", "User Already Exists");
        }
        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        return users.save(user);
    }
}
