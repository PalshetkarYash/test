package com.example.project.repository;

import com.example.project.model.ProductDetail;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDetailRepository extends JpaRepository<ProductDetail, Integer> {
    // ✅ NEW: Checks if a config is in use before deletion.
    boolean existsByConfigConfigId(Integer configId);
    List<ProductDetail> findByProductProductId(Integer productId);
}