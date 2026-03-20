package com.project.userinfo.controller;

import com.project.userinfo.dto.UserDTO;
import com.project.userinfo.model.UserLogin;
import com.project.userinfo.model.Users;
import com.project.userinfo.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody Users user) {
        Map<String, String> response = new HashMap<>();
        try {
            Users registeredUser = userService.registerUser(user);
            if (registeredUser != null) {
                response.put("message", "Registration successful");
                return ResponseEntity.ok(response);
            } else {
                response.put("error", "Registration failed");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
        } catch (Exception e) {
            e.printStackTrace(); // Log the error for debugging
            response.put("error", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserLogin user, HttpSession session) throws Exception {

        Map<String, String> response = new HashMap<>();

        // 1. Find user by username
        Users existingUser = userService.findByUserName(user.getUsername());
        if (existingUser == null) {
            response.put("error", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        // 2. Compare raw password with encoded password
        if (!passwordEncoder.matches(user.getPassword(), existingUser.getUserPassword())) {
            response.put("error", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        // 3. Generate token and return success
        String token = userService.generateToke(user.getUsername());
        session.setAttribute("user", existingUser);

        response.put("name", existingUser.getUserName());
        response.put("role", existingUser.getRole());
        response.put("message", "Login successful");
        response.put("token", token);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpSession session) {
        session.invalidate();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logout successful");
        return ResponseEntity.ok(response);
    }
}