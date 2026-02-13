package com.creatorconnect.marketplace.repository;

import com.creatorconnect.marketplace.entity.Transaction;
import com.creatorconnect.marketplace.entity.Transaction.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    
    List<Transaction> findByCampaignId(Long campaignId);
    
    List<Transaction> findByCampaignCreatorId(Long creatorId);
    
    @Query("SELECT SUM(t.creatorCommission) FROM Transaction t WHERE t.campaign.creator.id = :creatorId AND t.status = :status")
    Double sumCreatorEarnings(@Param("creatorId") Long creatorId, @Param("status") TransactionStatus status);
    
    @Query("SELECT SUM(t.ownerRevenue) FROM Transaction t WHERE t.campaign.product.owner.id = :ownerId AND t.status = :status")
    Double sumOwnerRevenue(@Param("ownerId") Long ownerId, @Param("status") TransactionStatus status);
    
    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.campaign.product.owner.id = :ownerId AND t.status = :status")
    Long countOwnerSales(@Param("ownerId") Long ownerId, @Param("status") TransactionStatus status);
    
    @Query("SELECT t FROM Transaction t WHERE t.campaign.creator.id = :creatorId " +
           "AND t.createdAt BETWEEN :startDate AND :endDate")
    List<Transaction> findCreatorTransactionsByDateRange(@Param("creatorId") Long creatorId,
                                                          @Param("startDate") LocalDateTime startDate,
                                                          @Param("endDate") LocalDateTime endDate);
}
