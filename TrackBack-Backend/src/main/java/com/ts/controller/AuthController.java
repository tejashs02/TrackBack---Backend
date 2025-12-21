package com.ts.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ts.dto.auth.LoginRequestDto;
import com.ts.dto.auth.RegisterRequestDto;
import com.ts.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	//Register
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterRequestDto request){
		authService.register(request);
		return ResponseEntity.status(HttpStatus.CREATED).body("Registration successfull. Please verify you email. ");
	}
	
	//Login 
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequestDto request){
		String token  = authService.login(request);
		return ResponseEntity.ok(token);
	}
	
}
