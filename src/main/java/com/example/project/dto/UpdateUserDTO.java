package com.example.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import com.example.project.model.LoyaltyStatus;

public record UpdateUserDTO(
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    String username,
    String phoneNo,
    @Email(message = "Email should be valid")
    String email,
    @Size(min = 8, message = "Password must be at least 8 characters long")
    String password,
    Integer loyaltyPoints,
    LoyaltyStatus loyalty
) {}