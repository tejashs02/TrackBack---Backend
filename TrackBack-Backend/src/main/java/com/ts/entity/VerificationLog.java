//package com.ts.entity;
//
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
//@Table(name = "verification_logs")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class VerificationLog {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    /* Related claim */
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "claim_id", nullable = false)
//    private ItemClaim claim;
//
//    /* Reviewer (ADMIN or ORG) */
//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "reviewer_id", nullable = false)
//    private User reviewer;
//
//    /* Action taken */
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false, length = 20)
//    private Action action;
//
//    /* Optional remark */
//    @Column(length = 500)
//    private String comment;
//
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
//    @PrePersist
//    protected void onCreate() {
//        this.createdAt = LocalDateTime.now();
//    }
//
//    /* Log action enum */
//    public enum Action {
//        AUTO_FLAGGED,
//        REVIEW_STARTED,
//        APPROVED,
//        REJECTED
//    }
//}
