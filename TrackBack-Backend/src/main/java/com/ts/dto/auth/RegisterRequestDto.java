package com.ts.dto.auth;

import lombok.Builder;
import lombok.Data;
@Data

public class RegisterRequestDto {
private String fullName;
private String email;
private String password;
}
