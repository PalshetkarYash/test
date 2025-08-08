package com.example.project.dto;

import java.math.BigDecimal;
import java.util.List;

public record CartDTO(
    Integer cartId,
    Integer userId,
    List<CartItemDTO> items,
    BigDecimal subtotal,
    BigDecimal tax,
    BigDecimal totalPayable
) {
    public record CartItemDTO(
        Integer productId,
        String productName,
        int quantity,
        BigDecimal price,
        BigDecimal lineTotal
    ) {}
}