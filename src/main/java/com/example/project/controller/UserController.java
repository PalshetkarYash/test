package com.example.project.controller;

import com.example.project.dto.UpdateUserDTO;
import com.example.project.model.Address;
import com.example.project.model.User;
import com.example.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable("userId") Integer userId) {
        return userService.getUserById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{userId}/addresses")
    public ResponseEntity<Address> addAddress(@PathVariable("userId") Integer userId, @RequestBody Address address) {
        return new ResponseEntity<>(userService.addAddressToUser(userId, address), HttpStatus.CREATED);
    }

    @PutMapping("/{userId}/addresses/{addressId}")
    public ResponseEntity<Address> updateAddress(
            @PathVariable("userId") Integer userId,
            @PathVariable("addressId") Integer addressId,
            @RequestBody Address addressDetails) {
        return ResponseEntity.ok(userService.updateUserAddress(userId, addressId, addressDetails));
    }
    

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(
        @PathVariable("userId") Integer userId,
        @RequestBody UpdateUserDTO userDetails) {
            
    User updatedUser = userService.updateUser(userId, userDetails);
    return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}/addresses/{addressId}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable("userId") Integer userId,
            @PathVariable("addressId") Integer addressId) {
        userService.deleteUserAddress(userId, addressId);
        return ResponseEntity.noContent().build();
    }
}