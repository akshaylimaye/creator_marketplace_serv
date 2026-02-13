package com.creatorconnect.marketplace.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    private String name;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;
    
    private String phoneNumber;
    
    private String profileImage;
    
    @Column(nullable = false)
    private Boolean isVerified = false;
    
    @Column(nullable = false)
    private Boolean isActive = true;
    
    // Creator specific fields
    private String instagramHandle;
    
    private Integer followerCount;
    
    private Double engagementRate;
    
    private String niche;
    
    @Column(columnDefinition = "TEXT")
    private String bio;
    
    // Product Owner specific fields
    private String businessName;
    
    private String businessRegistration;
    
    private String taxId;
    
    private String website;
    
    @Column(columnDefinition = "TEXT")
    private String businessDescription;
    
    // Bank details (for both roles)
    private String bankAccountNumber;
    
    private String bankName;
    
    private String bankIFSC;
    
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
    
    public enum UserRole {
        CREATOR,
        OWNER,
        ADMIN
    }
}
