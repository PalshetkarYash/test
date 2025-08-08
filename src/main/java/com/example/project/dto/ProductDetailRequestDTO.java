package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductDetailRequestDTO(
    @NotNull(message = "Config ID cannot be null")
    Integer configId,
    @NotBlank(message = "Config details cannot be blank")
    String configDtls // The value, e.g., "Blue" or "256GB"
) {}