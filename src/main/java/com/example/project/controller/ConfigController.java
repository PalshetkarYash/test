package com.example.project.controller;

import com.example.project.dto.ConfigRequestDTO;
import com.example.project.model.Config;
import com.example.project.service.ConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/configs")
public class ConfigController {

    @Autowired
    private ConfigService configService;

    @GetMapping
    public ResponseEntity<List<Config>> getAllConfigs() {
        return ResponseEntity.ok(configService.getAllConfigs());
    }

    @GetMapping("/{configId}")
    public ResponseEntity<Config> getConfigById(@PathVariable Integer configId) {
        return configService.getConfigById(configId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Config> createConfig(@RequestBody ConfigRequestDTO request) {
        return new ResponseEntity<>(configService.createConfig(request), HttpStatus.CREATED);
    }

    @PutMapping("/{configId}")
    public ResponseEntity<Config> updateConfig(@PathVariable Integer configId, @RequestBody ConfigRequestDTO request) {
        return ResponseEntity.ok(configService.updateConfig(configId, request));
    }

    @DeleteMapping("/{configId}")
    public ResponseEntity<Void> deleteConfig(@PathVariable Integer configId) {
        configService.deleteConfig(configId);
        return ResponseEntity.noContent().build();
    }
}