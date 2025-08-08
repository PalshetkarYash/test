package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;

// A simple record to hold the new status
public record UpdateOrderStatusDTO(
    @NotBlank(message = "New status cannot be blank") String newStatus
) {}