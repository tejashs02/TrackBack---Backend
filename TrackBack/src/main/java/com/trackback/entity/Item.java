package com.trackback.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "items", indexes = {
    @Index(name = "idx_item_user", columnList = "userId"),
    @Index(name = "idx_item_type", columnList = "type"),
    @Index(name = "idx_item_status", columnList = "status"),
    @Index(name = "idx_item_category", columnList = "category"),
    @Index(name = "idx_item_date", columnList = "dateLostFound")
})
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemType type;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false, length = 500)
    private String location;

    private Double latitude;
    private Double longitude;

    @Column(nullable = false)
    private LocalDateTime dateLostFound;

    @CreationTimestamp
    private LocalDateTime dateReported;

    @ElementCollection
    @CollectionTable(name = "item_images", joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "image_url", length = 500)
    private List<String> images;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ItemStatus status = ItemStatus.ACTIVE;

    @Column(length = 255)
    private String contactEmail;

    @Column(length = 20)
    private String contactPhone;

    @Enumerated(EnumType.STRING)
    private ContactMethod preferredContact = ContactMethod.EMAIL;

    private Double reward;

    @ElementCollection
    @CollectionTable(name = "item_tags", joinColumns = @JoinColumn(name = "item_id"))
    @Column(name = "tag", length = 50)
    private List<String> tags;

    private Long organizationId;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum ItemType {
        LOST, FOUND
    }

    public enum ItemStatus {
        ACTIVE, MATCHED, RESOLVED, ARCHIVED
    }

    public enum ContactMethod {
        EMAIL, PHONE
    }
}
