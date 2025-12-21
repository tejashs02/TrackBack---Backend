package com.ts.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* LOST or FOUND */
    @Enumerated(EnumType.STRING)
    @Column(name = "item_type", nullable = false, length = 10)
    private ItemType itemType;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 500)
    private String description;
 int x;
    @Column(length = 100)
    private String category;

    @Column(length = 100)
    private String location;

    /* Date when item was lost/found */
    private LocalDateTime incidentDate;

    /* Item owner (Lost user OR Found reporter) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /* Visibility control for security */
    @Column(nullable = false)
    private boolean active = true;

    /* Marked true only after claim approved */
    @Column(nullable = false)
    private boolean resolved = false;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    /* Lifecycle hooks */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    /* Enum */
    public enum ItemType {
        LOST,
        FOUND
    }
    
}
