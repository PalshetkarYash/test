package com.example.project.service;

import com.example.project.dto.CategoryRequestDTO;
import com.example.project.model.Category;
import com.example.project.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Override
    @Transactional(readOnly = true)
    public List<Category> getParentCategories() {
        return categoryRepository.findBySubCtgNameIsNull();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Category> getChildCategories(String parentName) {
        return categoryRepository.findBySubCtgName(parentName);
    }
    
    @Override
    @Transactional
    public Category createCategory(CategoryRequestDTO request) {
        Category category = new Category();
        category.setCtgId(request.ctgId());
        category.setCtgName(request.ctgName());
        category.setSubCtgName(request.subCtgName());
        category.setCtgImgPath(request.ctgImgPath());
        category.setFlag(request.flag());
        return categoryRepository.save(category);
    }

    @Override
    @Transactional
    public Category updateCategory(Integer categoryId, CategoryRequestDTO request) {
        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + categoryId));

        String oldName = existingCategory.getCtgName();
        String newName = request.ctgName();

        // If the category name is being changed, update all its children.
        if (newName != null && !newName.equals(oldName)) {
            List<Category> children = categoryRepository.findBySubCtgName(oldName);
            for (Category child : children) {
                child.setSubCtgName(newName);
            }
            categoryRepository.saveAll(children);
        }

        // Now, update the parent category itself
        existingCategory.setCtgId(request.ctgId());
        existingCategory.setCtgName(newName);
        existingCategory.setSubCtgName(request.subCtgName());
        existingCategory.setCtgImgPath(request.ctgImgPath());
        existingCategory.setFlag(request.flag());
        return categoryRepository.save(existingCategory);
    }

    @Override
    @Transactional
    public void deleteCategory(Integer categoryId) {
        Category categoryToDelete = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException("Category not found: " + categoryId));

        // Check if this category is a parent to any other categories.
        if (categoryRepository.existsBySubCtgName(categoryToDelete.getCtgName())) {
            throw new IllegalStateException("Cannot delete a category that has sub-categories. Please reassign or delete them first.");
        }
        
        categoryRepository.delete(categoryToDelete);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Category> getLastChildCategories() {
        return categoryRepository.findByFlag(true);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Category> getCategoryById(Integer categoryId) {
        return categoryRepository.findById(categoryId);
    }
}