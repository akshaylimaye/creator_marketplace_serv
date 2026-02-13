package com.creatorconnect.marketplace.repository;

import com.creatorconnect.marketplace.entity.User;
import com.creatorconnect.marketplace.entity.User.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByEmail(String email);
    
    Boolean existsByEmail(String email);
    
    Boolean existsByInstagramHandle(String instagramHandle);
    
    List<User> findByRole(UserRole role);
    
    List<User> findByRoleAndIsVerifiedTrue(UserRole role);
}
