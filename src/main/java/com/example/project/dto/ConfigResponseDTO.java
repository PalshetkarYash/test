package com.example.project.dto;

import com.example.project.model.Config;

public record ConfigResponseDTO(Integer id, String configKey) {
    public static ConfigResponseDTO fromEntity(Config config) {
        return new ConfigResponseDTO(config.getConfigId(), config.getConfigName());
    }
}