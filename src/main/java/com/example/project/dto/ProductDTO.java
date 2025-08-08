package com.example.project.dto;

import java.math.BigDecimal;
import java.util.List; // Import List

public record ProductDTO(
    Integer productId,
    String productName,
    String shortDescription,
    String longDescription,
    BigDecimal price,
    BigDecimal loyalPrice,
    BigDecimal loyaltyPoints,
    String imageUrl,
    String categoryName,
    List<ProductDetailDTO> details // This now correctly refers to the nested record
) {
    // ✅ FIX: Moved ProductDetailDTO to be a nested record here
    public record ProductDetailDTO(
        String name,
        String value
    ) {}
}