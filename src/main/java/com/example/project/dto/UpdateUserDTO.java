package com.example.project.dto;

import com.example.project.model.LoyaltyStatus;

// Using a record for a simple, immutable DTO

public record UpdateUserDTO(
    String username,
    String phoneNo,
    String email,
    String password,
    Integer loyaltyPoints,
    LoyaltyStatus loyalty
) {}