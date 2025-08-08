package com.example.project.repository;

import com.example.project.model.CartMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CartMasterRepository extends JpaRepository<CartMaster, Integer> {
    Optional<CartMaster> findByUser_UserId(Integer userId);
}