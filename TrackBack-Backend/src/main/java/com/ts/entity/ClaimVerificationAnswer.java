///*package com.ts.entity;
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
//@Table(name = "claim_verification_answers")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class ClaimVerificationAnswer {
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
//    /* Question asked to claimant */
//    @Column(nullable = false, length = 255)
//    private String question;
//
//    /* Claimant's answer */
//    @Column(nullable = false, length = 500)
//    private String answer;
//
//    /* Admin / ORG evaluation */
//    @Column
//    private Boolean correct;
//
//    @Column(updatable = false)
//    private LocalDateTime createdAt;
//
//    @PrePersist
//    protected void onCreate() {
//        this.createdAt = LocalDateTime.now();
//    }
//}*/
