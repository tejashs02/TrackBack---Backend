//package com.ts.entity;
//
//import java.time.LocalDateTime;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//
//@Entity
//@Table(name = "item_claims")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class ItemClaim {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    /* Claimed item */
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "item_id", nullable = false)
//    private Item item;
//
//    /* Claiming user */
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "claimant_id", nullable = false)
//    private User claimant;
//
//    /* Claim lifecycle */
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false, length = 30)
//    private ClaimStatus status;
//
//    /* Auto fraud detection score */
//    @Column(nullable = false)
//    private int fraudScore = 0;
//
//    /* Admin / ORG remarks *///work 
//    @Column(length = 500)
//    private String reviewComment;
//
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
//    private LocalDateTime updatedAt;
//
//    /* Lifecycle hooks */
//    @PrePersist
//    protected void onCreate() {
//        this.createdAt = LocalDateTime.now();
//        this.updatedAt = this.createdAt;
//        this.status = ClaimStatus.PENDING;
//    }
//
//    @PreUpdate
//    protected void onUpdate() {
//        this.updatedAt = LocalDateTime.now();
//    }
//
//    /* Claim status */
//    public enum ClaimStatus {
//        PENDING,
//        AUTO_FLAGGED,
//        UNDER_REVIEW,
//        APPROVED,
//        REJECTED
//    }
//}
//*/