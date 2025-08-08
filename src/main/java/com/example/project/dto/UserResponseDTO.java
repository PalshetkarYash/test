package com.example.project.dto;

import com.example.project.model.LoyaltyStatus;
import java.util.List;

public record UserResponseDTO(
    Integer userId,
    String username,
    String phoneNo,
    String email,
    Integer loyaltyPoints,
    LoyaltyStatus loyalty,
    List<AddressResponseDTO> addresses
) {} // No method body is needed