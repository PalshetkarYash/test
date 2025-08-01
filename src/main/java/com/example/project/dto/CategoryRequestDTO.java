package com.example.project.dto;

public record CategoryRequestDTO(
	Integer ctgMasterId,	
    String ctgId,
    String ctgName,
    String subCtgName, // The name of the parent category, or null
    String ctgImgPath,
    Boolean flag
) {}