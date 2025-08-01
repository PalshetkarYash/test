package com.example.project.service;

import com.example.project.dto.ConfigRequestDTO;
import com.example.project.model.Config;
import com.example.project.repository.ConfigRepository;
import com.example.project.repository.ProductDetailRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ConfigServiceImpl implements ConfigService {

    @Autowired private ConfigRepository configRepository;
    @Autowired private ProductDetailRepository productDetailRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Config> getAllConfigs() {
        return configRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Config> getConfigById(Integer configId) {
        return configRepository.findById(configId);
    }

    @Override
    @Transactional
    public Config createConfig(ConfigRequestDTO request) {
        Config newConfig = new Config();
        newConfig.setConfigName(request.configName());
        return configRepository.save(newConfig);
    }

    @Override
    @Transactional
    public Config updateConfig(Integer configId, ConfigRequestDTO request) {
        Config existingConfig = configRepository.findById(configId)
                .orElseThrow(() -> new EntityNotFoundException("Config not found: " + configId));
        existingConfig.setConfigName(request.configName());
        return configRepository.save(existingConfig);
    }

    @Override
    @Transactional
    public void deleteConfig(Integer configId) {
        // Safety check: Prevent deleting a config that is currently in use by any product.
        if (productDetailRepository.existsByConfigConfigId(configId)) {
            throw new IllegalStateException("Cannot delete config: it is currently in use by one or more products.");
        }
        if (!configRepository.existsById(configId)) {
            throw new EntityNotFoundException("Config not found: " + configId);
        }
        configRepository.deleteById(configId);
    }
}