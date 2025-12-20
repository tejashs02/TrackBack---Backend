package com.trackback.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MatchDto {
    private Long id;
    private Long lostItemId;
    private Long foundItemId;
    private BigDecimal similarityScore;
    private String status;
    private Long verifiedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Item details for display
    private ItemDto lostItem;
    private ItemDto foundItem;
}
