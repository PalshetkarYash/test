package com.example.project.controller;

import com.example.project.dto.AddressResponseDTO;
import com.example.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    @Autowired
    private UserService userService; // The logic is still in UserService for simplicity

    // ✅ NEW: Endpoint to search for addresses by city
    // Example URL: /api/addresses/search?city=Mumbai
    @GetMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AddressResponseDTO>> findAddressesByCity(@RequestParam("city") String city) {
        return ResponseEntity.ok(userService.getAddressesByCity(city));
    }
}