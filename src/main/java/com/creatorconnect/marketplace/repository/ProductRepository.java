package com.creatorconnect.marketplace.repository;

import com.creatorconnect.marketplace.entity.Product;
import com.creatorconnect.marketplace.entity.Product.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    List<Product> findByOwnerId(Long ownerId);
    
    Page<Product> findByStatus(ProductStatus status, Pageable pageable);
    
    Page<Product> findByCategory(String category, Pageable pageable);
    
    @Query("SELECT p FROM Product p WHERE p.status = :status " +
           "AND (:category IS NULL OR p.category = :category) " +
           "AND (:search IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Product> findProducts(@Param("status") ProductStatus status,
                               @Param("category") String category,
                               @Param("search") String search,
                               Pageable pageable);
                               
    Long countByOwnerIdAndStatus(Long ownerId, ProductStatus status);
}
