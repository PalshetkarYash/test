package com.example.project.dto;

import java.math.BigDecimal;

public record ProductRequestDTO(
    Integer ctgMasterId,
    String prodName,
    String prodSdesc,
    String prodBdesc,
    BigDecimal mrpPrice,
    BigDecimal loyaltyPoints,
    String productImg,
    BigDecimal loyalPrice
) {}