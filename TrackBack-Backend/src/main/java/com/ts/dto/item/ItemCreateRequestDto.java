package com.ts.dto.item;

import java.time.LocalDateTime;

import com.ts.entity.Item.ItemType;

import lombok.Data;

/**
 * ItemCreateRequestDto
 * Used when user creates a LOST or FOUND item
 */
@Data
public class ItemCreateRequestDto {

    /* LOST or FOUND */
    private ItemType itemType;

    private String title;

    private String description;

    private String category;

    private String location;

    /* Date when item was lost or found */
    private LocalDateTime incidentDate;
}
