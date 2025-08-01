package com.example.project.service;

import com.example.project.dto.ConfigRequestDTO;
import com.example.project.model.Config;

import java.util.List;
import java.util.Optional;

public interface ConfigService {
    
    /**
     * Retrieves a list of all available configuration types.
     */
    List<Config> getAllConfigs();

    /**
     * Retrieves a single configuration type by its ID.
     */
    Optional<Config> getConfigById(Integer configId);
    
    /**
     * Creates a new configuration type (e.g., 'Warranty').
     */
    Config createConfig(ConfigRequestDTO request);
    
    /**
     * Updates an existing configuration type's name.
     */
    Config updateConfig(Integer configId, ConfigRequestDTO request);

    /**
     * Deletes a configuration type.
     */
    void deleteConfig(Integer configId);
}