package com.creatorconnect.marketplace.dto;

import com.creatorconnect.marketplace.entity.User.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Role is required")
    private String role; // "CREATOR" or "OWNER"
    
    private String phoneNumber;
    
    // Creator specific fields
    private String instagramHandle;
    private String niche;
    private String bio;
    
    // Owner specific fields
    private String businessName;
    private String businessRegistration;
    private String website;
    private String businessDescription;
    
    public UserRole getRoleEnum() {
        return UserRole.valueOf(role.toUpperCase());
    }
}
