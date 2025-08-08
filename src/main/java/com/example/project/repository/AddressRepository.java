package com.example.project.repository;

import com.example.project.model.Address;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {
	 
    // ✅ NEW: Finds all addresses for a given user ID.
    List<Address> findByUser_UserId(Integer userId);

    // ✅ NEW: Finds all addresses in a given city, ignoring case.
    List<Address> findByCityIgnoreCase(String city);
}