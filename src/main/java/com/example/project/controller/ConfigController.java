package com.example.project.controller;

import com.example.project.dto.ConfigRequestDTO;
import com.example.project.dto.ConfigResponseDTO;
import com.example.project.service.ConfigService;import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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
    public ResponseEntity<List<ConfigResponseDTO>> getAllConfigs() {
        return ResponseEntity.ok(configService.getAllConfigs());
    }

    @GetMapping("/{configId}")
    public ResponseEntity<ConfigResponseDTO> getConfigById(@PathVariable Integer configId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(configService.getConfigById(configId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConfigResponseDTO> createConfig(@Valid @RequestBody ConfigRequestDTO request) {
        return new ResponseEntity<>(configService.createConfig(request), HttpStatus.CREATED);
    }

    @PutMapping("/{configId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConfigResponseDTO> updateConfig(@PathVariable Integer configId, @Valid @RequestBody ConfigRequestDTO request) {
        return ResponseEntity.ok(configService.updateConfig(configId, request));
    }

    @DeleteMapping("/{configId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteConfig(@PathVariable Integer configId) {
        configService.deleteConfig(configId);
        return ResponseEntity.noContent().build();
    }
}