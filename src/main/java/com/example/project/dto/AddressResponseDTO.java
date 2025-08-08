package com.example.project.dto;

public record AddressResponseDTO(
    Integer addressId,
    String addressline,
    String city,
    Integer pincode,
    String state
) {}