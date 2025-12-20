package com.ts.security;

import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
	private final String SECRET_KEY = "trackback_secret_key";
	private final long EXPIRATION_TIME = 1000*60*60;
	
	public String generateToken(String email,String role) {
		return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
	}
	public String extractEmail(String token) {
		return getClaims(token).getSubject();
	}
	public String exactRole(String token) {
		return (String) getClaims(token).get("role");
	}
	
	public boolean isTokenValid(String token) {
		try {
			getClaims(token);
			return true;
		}catch(Exception e) {
			return false;
		}
	}
	private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}
