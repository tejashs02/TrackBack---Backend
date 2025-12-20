package com.ts.service;

import com.ts.dto.auth.*;

public interface AuthService {
	void register(RegisterRequestDto request);
	String login(LoginRequestDto request);
}
