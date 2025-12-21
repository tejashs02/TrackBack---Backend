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
//@Table(name = "item_images")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class ItemImage {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    /* Owning item */
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "item_id", nullable = false)
//    private Item item;
//
//    /* Stored file reference (NOT raw image) */
//    @Column(nullable = false, length = 255)
//    private String imageUrl;
//
//    /* Primary image for listing */
//    @Column(nullable = false)
//    private boolean primaryImage = false;
//
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
//    @PrePersist
//    protected void onCreate() {
//        this.createdAt = LocalDateTime.now();
//    }
//}
