package com.example.project.controller;

import com.example.project.dto.CategoryRequestDTO;
import com.example.project.dto.CategoryResponseDTO;
import com.example.project.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/parents")
    public ResponseEntity<List<CategoryResponseDTO>> getParentCategories() {
        return ResponseEntity.ok(categoryService.getParentCategories());
    }
    
    // ✅ FIX: Changed path and added name to @PathVariable
    @GetMapping("/{parentName}/children")
    public ResponseEntity<List<CategoryResponseDTO>> getChildCategories(@PathVariable("parentName") String parentName) {
        return ResponseEntity.ok(categoryService.getChildCategories(parentName));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO request) {
        CategoryResponseDTO newCategory = categoryService.createCategory(request);
        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
    }

    // ✅ FIX: Added name to @PathVariable
    @PutMapping("/{ctgMasterId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryResponseDTO> updateCategory(
            @PathVariable("ctgMasterId") Integer ctgMasterId,
            @Valid @RequestBody CategoryRequestDTO request) {
        return ResponseEntity.ok(categoryService.updateCategory(ctgMasterId, request));
    }
    
    @GetMapping("/leaves")
    public ResponseEntity<List<CategoryResponseDTO>> getLastChildCategories() {
        return ResponseEntity.ok(categoryService.getLastChildCategories());
    }
    
    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable("categoryId") Integer categoryId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(categoryService.getCategoryById(categoryId));
    }
    
    // ✅ FIX: Added name to @PathVariable
    @DeleteMapping("/{ctgMasterId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable("ctgMasterId") Integer ctgMasterId) {
        categoryService.deleteCategory(ctgMasterId);
        return ResponseEntity.noContent().build();
    }
}