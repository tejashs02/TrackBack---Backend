package com.ts.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    /*
     * Secret key must be at least 256 bits for HS256
     * (32+ characters recommended)
     * In production → move this to env / config
     */
    private static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                "trackback-secret-key-trackback-secret-key".getBytes()
            );

    private static final long EXPIRATION_TIME =
            1000 * 60 * 60; // 1 hour

    /* =========================
       TOKEN GENERATION
       ========================= */

    public String generateToken(String email, String role) {
    	System.err.println("Generating JWT...");

        return Jwts.builder()
                .setSubject(email)              // identity
                .claim("role", role)            // authorization
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION_TIME)
                )
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    /* =========================
       TOKEN EXTRACTION
       ========================= */

    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    /* =========================
       TOKEN VALIDATION
       ========================= */

    public boolean isTokenValid(String token) {
        try {
            getClaims(token); // parsing = validation
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    /* =========================
       INTERNAL HELPER
       ========================= */

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
