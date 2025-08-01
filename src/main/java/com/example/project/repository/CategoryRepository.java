package com.example.project.repository;

import com.example.project.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    List<Category> findBySubCtgNameIsNull();
    List<Category> findBySubCtgName(String parentName);
    boolean existsBySubCtgName(String parentName);
    
    @Query("SELECT c FROM Category c WHERE c.subCtgName = :parentName")
    List<Category> findChildrenWithCustomQuery(@Param("parentName") String parentName);
    
    List<Category> findByFlag(Boolean flag);

}