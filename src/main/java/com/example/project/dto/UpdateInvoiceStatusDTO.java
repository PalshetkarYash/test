package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateInvoiceStatusDTO(
    @NotBlank(message = "New status cannot be blank") String newStatus
) {}