package com.example.project.dto;

public record ProductDetailRequestDTO(
    Integer configId,
    String configDtls // The value, e.g., "Blue" or "256GB"
) {}