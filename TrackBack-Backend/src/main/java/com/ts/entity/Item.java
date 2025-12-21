package com.ts.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

/**
 * Item Entity
 * Represents a LOST or FOUND item reported by a user
 */
@Entity
@Table(name = "items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    /* =========================
       PRIMARY KEY
       ========================= */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* =========================
       ITEM TYPE
       LOST  -> user lost an item
       FOUND -> user found an item
       ========================= */
    @Enumerated(EnumType.STRING)
    @Column(name = "item_type", nullable = false, length = 10)
    private ItemType itemType;

    /* =========================
       ITEM STATUS (Lifecycle)
       ACTIVE   -> item visible & open
       CLAIMED  -> someone has claimed it
       RESOLVED -> claim verified & closed
       ========================= */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private ItemStatus status;

    /* =========================
       BASIC ITEM DETAILS
       ========================= */
    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(length = 100)
    private String category;

    @Column(length = 100)
    private String location;

    /* Date when item was actually lost or found */
    private LocalDateTime incidentDate;

    /* =========================
       ITEM OWNER
       Lost item owner OR Found item reporter
       Linked with User entity
       ========================= */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    /* =========================
       AUDIT FIELDS
       ========================= */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /* =========================
       LIFECYCLE HOOKS
       ========================= */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = ItemStatus.ACTIVE; // default business state
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    /* =========================
       ENUMS
       ========================= */

    public enum ItemType {
        LOST,
        FOUND
    }

    public enum ItemStatus {
        ACTIVE,
        CLAIMED,
        RESOLVED
    }
}
