package com.ts.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ts.dto.auth.LoginRequestDto;
import com.ts.dto.auth.RegisterRequestDto;
import com.ts.entity.User;
import com.ts.entity.User.Role;
import com.ts.repository.UserRepository;
import com.ts.security.JwtUtil;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    /* =========================
       REGISTER
       ========================= */

    @Override
    public void register(RegisterRequestDto request) {

        // 1️⃣ Email uniqueness check
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        // 2️⃣ Build User entity (CONTROLLED fields only)
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)                 // default role
                .active(true)                    // enabled by admin/system
                .emailVerified(false)            // must verify email
                .build();

        // 3️⃣ Persist
        userRepository.save(user);

        // 4️⃣ Email sending will be added later (out of scope now)
    }

    /* =========================
       LOGIN
       ========================= */

    @Override
    public String login(LoginRequestDto request) {
    	
        // 1️⃣ Fetch user by email
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        System.err.println("LOGIN STEP 1 OK");
    	System.err.println("User: " + user.getEmail());
    	System.err.println("Role: " + user.getRole());

        // 2️⃣ Check password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        // 3️⃣ Account status checks
        if (!user.isEnabled()) {
            throw new IllegalStateException("Account is not active or email not verified");
        }

        // 4️⃣ Generate JWT
        return jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );
    }
}
