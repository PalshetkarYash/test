package com.example.project.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AddressRequestDTO(
    @NotBlank(message = "Address line cannot be blank")
    String addressline,
    @NotBlank(message = "City cannot be blank")
    String city,
    @NotNull(message = "Pincode cannot be null")
    @Min(value = 100000, message = "Pincode must be a 6-digit number")
    @Max(value = 999999, message = "Pincode must be a 6-digit number")
    Integer pincode,
    @NotBlank(message = "State cannot be blank")
    String state
) {}