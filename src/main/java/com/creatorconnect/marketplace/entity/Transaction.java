package com.creatorconnect.marketplace.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;
    
    @Column(nullable = false)
    private String orderId;
    
    private String customerEmail;
    
    @Column(nullable = false)
    private Double productPrice;
    
    @Column(nullable = false)
    private String couponCodeUsed;
    
    private Double discountAmount;
    
    @Column(nullable = false)
    private Double creatorCommission;
    
    @Column(nullable = false)
    private Double platformCommission;
    
    @Column(nullable = false)
    private Double ownerRevenue;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status = TransactionStatus.PENDING;
    
    private String paymentId;
    
    private String paymentMethod;
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime completedAt;
    
    public enum TransactionStatus {
        PENDING,
        COMPLETED,
        REFUNDED,
        FAILED
    }
}
