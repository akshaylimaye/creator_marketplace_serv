package com.creatorconnect.marketplace.repository;

import com.creatorconnect.marketplace.entity.Campaign;
import com.creatorconnect.marketplace.entity.Campaign.CampaignStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    
    List<Campaign> findByCreatorId(Long creatorId);
    
    List<Campaign> findByProductOwnerId(Long ownerId);
    
    List<Campaign> findByCreatorIdAndStatus(Long creatorId, CampaignStatus status);
    
    List<Campaign> findByProductIdAndStatus(Long productId, CampaignStatus status);
    
    Optional<Campaign> findByCouponCode(String couponCode);
    
    Boolean existsByCouponCode(String couponCode);
    
    Long countByCreatorIdAndStatus(Long creatorId, CampaignStatus status);
    
    Long countByProductOwnerIdAndStatus(Long ownerId, CampaignStatus status);
}
