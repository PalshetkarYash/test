package com.example.project.service;

import com.example.project.dto.CategoryRequestDTO;
import com.example.project.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> getParentCategories();
    List<Category> getChildCategories(String parentName);
    Category createCategory(CategoryRequestDTO request);
    Category updateCategory(Integer categoryId, CategoryRequestDTO request);
    void deleteCategory(Integer categoryId);
    List<Category> getLastChildCategories();
    Optional<Category> getCategoryById(Integer categoryId);
}