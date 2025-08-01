package com.ts.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ts.entity.User;
import com.ts.security.JwtUtil;
import com.ts.service.IUserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private IUserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Register API (unchanged)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body("User already exists!");
        }

        User registered = userService.registerUser(user);
        return ResponseEntity.ok(registered);
    }

    // ✅ Login API (Step 1 of MFA)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User dbUser = userService.findByUsername(user.getUsername());

        if (dbUser == null || !passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }

        // 👉 OTP required after valid password
        Map<String, Object> response = new HashMap<>();
        response.put("mfaRequired", true); // trigger frontend OTP UI
        response.put("username", dbUser.getUsername());
        return ResponseEntity.ok(response);
    }

    // ✅ MFA OTP Verification (Step 2)
    @PostMapping("/mfa/verify")
    public ResponseEntity<?> verifyOtp(@RequestParam String username, @RequestParam String otp) {
        if (!"123456".equals(otp)) {
            return ResponseEntity.status(401).body("Invalid OTP");
        }

        User user = userService.findByUsername(username);
        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        String token = JwtUtil.generateToken(user.getUsername());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login successful!");
        response.put("username", user.getUsername());
        response.put("role", user.getRole().name());
        response.put("token", token); // ✅ Include token

        return ResponseEntity.ok(response);
    }


}
