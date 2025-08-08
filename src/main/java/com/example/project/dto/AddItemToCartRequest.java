package com.example.project.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddItemToCartRequest(
    @NotNull(message = "Product ID cannot be null") Integer productId, 
    @Positive(message = "Quantity must be positive") int quantity) {}