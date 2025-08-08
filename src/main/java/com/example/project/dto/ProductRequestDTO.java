package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.List;

public record ProductRequestDTO(
    @NotNull(message = "Category ID cannot be null")
    Integer ctgMasterId,
    @NotBlank(message = "Product name cannot be blank")
    String prodName,
    String prodSdesc,
    String prodBdesc,
    @NotNull(message = "MRP price cannot be null")
    @Positive(message = "MRP price must be positive")
    BigDecimal mrpPrice,
    BigDecimal loyaltyPoints,
    String productImg,
    BigDecimal loyalPrice,
    List<ProductDetailDTO> details // Add a list for details
) {
    public record ProductDetailDTO(
        @NotNull(message = "Config ID cannot be null") Integer configId, 
        @NotBlank(message = "Config details cannot be blank") String configDtls
    ) {}
}