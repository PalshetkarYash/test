package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;

public record CheckoutRequest(
    @NotBlank(message = "Shipping address cannot be blank") String shippingAddress
) {}