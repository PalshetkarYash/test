package com.example.project.service;

import com.example.project.dto.UpdateUserDTO;
import com.example.project.model.Address;
import com.example.project.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    Optional<User> getUserById(Integer userId);
    List<User> getAllUsers();
    Address addAddressToUser(Integer userId, Address address);
    Address updateUserAddress(Integer userId, Integer addressId, Address addressDetails);
    void deleteUserAddress(Integer userId, Integer addressId);
    User updateUser(Integer userId, UpdateUserDTO userDetails);
}