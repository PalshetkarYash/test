package com.example.project.dto;

import jakarta.validation.constraints.Positive;

public record UpdateQuantityRequest(
    @Positive(message = "Quantity must be positive") int quantity
) {}