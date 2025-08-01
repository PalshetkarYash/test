package com.example.project.controller;

import com.example.project.dto.CategoryRequestDTO;
import com.example.project.model.Category;
import com.example.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public ResponseEntity<List<Category>> getParentCategories() {
        return ResponseEntity.ok(categoryService.getParentCategories());
    }
    
    // ✅ FIX: Changed path and added name to @PathVariable
    @GetMapping("/{parentName}/children")
    public ResponseEntity<List<Category>> getChildCategories(@PathVariable("parentName") String parentName) {
        return ResponseEntity.ok(categoryService.getChildCategories(parentName));
    }
    
    @PostMapping
    public ResponseEntity<Category> createCategory(@RequestBody CategoryRequestDTO request) {
        Category newCategory = categoryService.createCategory(request);
        return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
    }

    // ✅ FIX: Added name to @PathVariable
    @PutMapping("/{ctgMasterId}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable("ctgMasterId") Integer ctgMasterId,
            @RequestBody CategoryRequestDTO request) {
        return ResponseEntity.ok(categoryService.updateCategory(ctgMasterId, request));
    }
    

    @GetMapping("/leaves")
    public ResponseEntity<List<Category>> getLastChildCategories() {
    return ResponseEntity.ok(categoryService.getLastChildCategories());
    }
    
    @GetMapping("/{categoryId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable("categoryId") Integer categoryId) {
        return categoryService.getCategoryById(categoryId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // ✅ FIX: Added name to @PathVariable
    @DeleteMapping("/{ctgMasterId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("ctgMasterId") Integer ctgMasterId) {
        categoryService.deleteCategory(ctgMasterId);
        return ResponseEntity.noContent().build();
    }
}