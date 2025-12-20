package com.trackback.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for User entity.
 * This hides sensitive fields (like password) and is used in controllers.
 */
@Data
@NoArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    /**
     * Hide password in API responses.
     */
    @JsonIgnore
    private String password;

    private String role;

    private String avatarUrl;

    private String phone;

    private String address;

    /**
     * Flags for status and verification.
     */
    private Boolean isActive = true;

    private Boolean isVerified = false;

    private Long organizationId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime lastLoginAt;
}
