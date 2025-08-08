package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequestDTO(
	Integer ctgMasterId,	
    String ctgId,
    @NotBlank(message = "Category name cannot be blank")
    String ctgName,
    String subCtgName, // The name of the parent category, or null
    String ctgImgPath,
    Boolean flag
) {}