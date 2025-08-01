package com.example.project.model;

import jakarta.persistence.*;

@Entity
@Table(name = "config_master")
public class Config {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "config_id")
    private Integer configId;

    @Column(name = "config_name", nullable = false, unique = true, length = 100)
    private String configName;

    // Getters and Setters
    public Integer getConfigId() { return configId; }
    public void setConfigId(Integer configId) { this.configId = configId; }
    public String getConfigName() { return configName; }
    public void setConfigName(String configName) { this.configName = configName; }
}