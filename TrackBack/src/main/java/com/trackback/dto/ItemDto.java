package com.trackback.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItemDto {
    private Long id;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotBlank(message = "Type is required")
    private String type; // LOST or FOUND

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    private String description;

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Location is required")
    private String location;

    private Double latitude;
    private Double longitude;

    @NotNull(message = "Date lost/found is required")
    private LocalDateTime dateLostFound;

    private LocalDateTime dateReported;
    private List<String> images;
    private String status;
    private String contactEmail;
    private String contactPhone;
    private String preferredContact;
    private Double reward;
    private List<String> tags;
    private Long organizationId;
    private LocalDateTime updatedAt;
}
