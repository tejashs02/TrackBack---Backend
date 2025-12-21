package com.ts.dto.item;

import java.time.LocalDateTime;

import com.ts.entity.Item.ItemStatus;
import com.ts.entity.Item.ItemType;

import lombok.Builder;
import lombok.Data;

/**
 * ItemResponseDto
 * Safe response object sent to clients
 */
@Data
@Builder
public class ItemResponseDto {

    private Long id;

    private ItemType itemType;

    private ItemStatus status;

    private String title;

    private String description;

    private String category;

    private String location;

    private LocalDateTime incidentDate;

    private LocalDateTime createdAt;

    /* Owner info (safe fields only) */
    private Long userId;

    private String ownerName;
}
