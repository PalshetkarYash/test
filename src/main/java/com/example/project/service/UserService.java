package com.example.project.service;

import com.example.project.dto.AddressRequestDTO;
import com.example.project.dto.AddressResponseDTO;
import com.example.project.dto.CreateUserRequestDTO;
import com.example.project.dto.UpdateUserDTO;
import com.example.project.dto.UserResponseDTO;
import java.util.List;
import java.util.Optional;

public interface UserService {
    // User methods
    UserResponseDTO createUser(CreateUserRequestDTO request);
    List<UserResponseDTO> getAllUsers();
    Optional<UserResponseDTO> getUserById(Integer userId);
    Optional<UserResponseDTO> getUserByUsername(String username);
    UserResponseDTO updateUser(Integer userId, UpdateUserDTO userDetails);
    void deleteUser(Integer userId);

    // Address methods
    List<AddressResponseDTO> getAddressesByUserId(Integer userId);
    List<AddressResponseDTO> getAddressesByCity(String city);
    AddressResponseDTO addAddressToUser(Integer userId, AddressRequestDTO addressRequest);
    AddressResponseDTO updateUserAddress(Integer userId, Integer addressId, AddressRequestDTO addressRequest);
    void deleteUserAddress(Integer userId, Integer addressId);
}