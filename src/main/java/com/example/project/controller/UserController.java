package com.example.project.controller;

import com.example.project.dto.AddressRequestDTO;
import com.example.project.dto.AddressResponseDTO;
import com.example.project.dto.UpdateUserDTO;
import com.example.project.dto.UserResponseDTO;
import com.example.project.model.User;
import com.example.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // --- Admin-only User Management Endpoints ---
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable("userId") Integer userId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping("/username/{username}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> getUserByUsername(@PathVariable("username") String username) {
        return ResponseEntity.ok(userService.getUserByUsername(username));
    }

    @PutMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable("userId") Integer userId,
            @Valid @RequestBody UpdateUserDTO userDetails) {
        return ResponseEntity.ok(userService.updateUser(userId, userDetails));
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    // --- Current User's Address Management ---
    // These endpoints are secure as they operate on the authenticated user's context.

    @GetMapping("/me/addresses")
    public ResponseEntity<List<AddressResponseDTO>> getMyAddresses(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(userService.getAddressesByUserId(currentUser.getUserId()));
    }

    @PostMapping("/me/addresses")
    public ResponseEntity<AddressResponseDTO> addMyAddress(
            @AuthenticationPrincipal User currentUser,
            @Valid @RequestBody AddressRequestDTO addressRequest) {
        AddressResponseDTO newAddress = userService.addAddressToUser(currentUser.getUserId(), addressRequest);
        return new ResponseEntity<>(newAddress, HttpStatus.CREATED);
    }

    @PutMapping("/me/addresses/{addressId}")
    public ResponseEntity<AddressResponseDTO> updateMyAddress(
            @AuthenticationPrincipal User currentUser,
            @PathVariable("addressId") Integer addressId,
            @Valid @RequestBody AddressRequestDTO addressRequest) {
        return ResponseEntity.ok(userService.updateUserAddress(currentUser.getUserId(), addressId, addressRequest));
    }

    @DeleteMapping("/me/addresses/{addressId}")
    public ResponseEntity<Void> deleteMyAddress(
            @AuthenticationPrincipal User currentUser,
            @PathVariable("addressId") Integer addressId) {
        userService.deleteUserAddress(currentUser.getUserId(), addressId);
        return ResponseEntity.noContent().build();
    }
}