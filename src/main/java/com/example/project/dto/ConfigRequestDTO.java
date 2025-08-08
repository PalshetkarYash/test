package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;

public record ConfigRequestDTO(
    @NotBlank(message = "Config name cannot be blank")
    String configName
) {}