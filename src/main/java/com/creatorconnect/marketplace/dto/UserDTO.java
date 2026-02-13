package com.creatorconnect.marketplace.dto;

import com.creatorconnect.marketplace.entity.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private String name;
    private String role;
    private String phoneNumber;
    private String profileImage;
    private Boolean isVerified;
    
    // Creator fields
    private String instagramHandle;
    private Integer followerCount;
    private Double engagementRate;
    private String niche;
    private String bio;
    
    // Owner fields
    private String businessName;
    private String businessRegistration;
    private String website;
    private String businessDescription;
    
    private LocalDateTime createdAt;
    
    public static UserDTO fromEntity(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setRole(user.getRole().toString());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setProfileImage(user.getProfileImage());
        dto.setIsVerified(user.getIsVerified());
        
        // Creator fields
        dto.setInstagramHandle(user.getInstagramHandle());
        dto.setFollowerCount(user.getFollowerCount());
        dto.setEngagementRate(user.getEngagementRate());
        dto.setNiche(user.getNiche());
        dto.setBio(user.getBio());
        
        // Owner fields
        dto.setBusinessName(user.getBusinessName());
        dto.setBusinessRegistration(user.getBusinessRegistration());
        dto.setWebsite(user.getWebsite());
        dto.setBusinessDescription(user.getBusinessDescription());
        
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
}
