package com.example.project.service;

import com.example.project.dto.*;
import com.example.project.model.Address;
import com.example.project.model.LoyaltyStatus;
import com.example.project.model.User;
import com.example.project.repository.AddressRepository;
import com.example.project.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


@Override
@Transactional
public UserResponseDTO createUser(CreateUserRequestDTO request) {
    if (userRepository.findByUsername(request.username()).isPresent()) {
        throw new IllegalStateException("Username already taken: " + request.username());
    }
    if (userRepository.findByEmail(request.email()).isPresent()) {
        throw new IllegalStateException("Email already registered: " + request.email());
    }
    
    User user = new User();
    user.setUsername(request.username());
    user.setEmail(request.email());
    user.setPhoneNo(request.phoneNo());
    user.setPassword(passwordEncoder.encode(request.password()));
    
    // ✅ FIX: Set default values securely on the server.
    user.setRole("ROLE_USER"); // New users are always standard users.
    user.setLoyaltyPoints(0);   // New users always start with 0 points.
    user.setLoyalty(request.loyalty() != null ? request.loyalty() : LoyaltyStatus.no);

    if (request.addresses() != null && !request.addresses().isEmpty()) {
        List<Address> addressEntities = request.addresses().stream()
            .map(dto -> {
                Address address = new Address();
                address.setAddressline(dto.addressline());
                address.setCity(dto.city());
                address.setPincode(dto.pincode());
                address.setState(dto.state());
                address.setUser(user);
                return address;
            })
            .collect(Collectors.toList());
        user.setAddresses(addressEntities);
    }

    User savedUser = userRepository.save(user);
    return convertToUserDTO(savedUser);
}

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToUserDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserResponseDTO> getUserById(Integer userId) {
        return userRepository.findById(userId).map(this::convertToUserDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserResponseDTO> getUserByUsername(String username) {
        return userRepository.findByUsername(username).map(this::convertToUserDTO);
    }

    @Override
    @Transactional
    public UserResponseDTO updateUser(Integer userId, UpdateUserDTO userDetails) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

        if (userDetails.username() != null) existingUser.setUsername(userDetails.username());
        if (userDetails.phoneNo() != null) existingUser.setPhoneNo(userDetails.phoneNo());
        if (userDetails.email() != null) existingUser.setEmail(userDetails.email());
        if (userDetails.password() != null) {
            existingUser.setPassword(passwordEncoder.encode(userDetails.password()));
        }
        if (userDetails.loyaltyPoints() != null) existingUser.setLoyaltyPoints(userDetails.loyaltyPoints());
        if (userDetails.loyalty() != null) existingUser.setLoyalty(userDetails.loyalty());
        
        User updatedUser = userRepository.save(existingUser);
        return convertToUserDTO(updatedUser);
    }
    
    @Override
    @Transactional
    public void deleteUser(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new EntityNotFoundException("User not found with id: " + userId);
        }
        userRepository.deleteById(userId);
    }

    // --- Address Methods ---

    @Override
    @Transactional(readOnly = true)
    public List<AddressResponseDTO> getAddressesByUserId(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new EntityNotFoundException("User not found with id: " + userId);
        }
        return addressRepository.findByUser_UserId(userId).stream()
                .map(this::convertToAddressDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AddressResponseDTO> getAddressesByCity(String city) {
        return addressRepository.findByCityIgnoreCase(city).stream()
                .map(this::convertToAddressDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AddressResponseDTO addAddressToUser(Integer userId, AddressRequestDTO addressRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
        
        Address newAddress = new Address();
        newAddress.setUser(user);
        newAddress.setAddressline(addressRequest.addressline());
        newAddress.setCity(addressRequest.city());
        newAddress.setPincode(addressRequest.pincode());
        newAddress.setState(addressRequest.state());
        
        return convertToAddressDTO(addressRepository.save(newAddress));
    }

    @Override
    @Transactional
    public AddressResponseDTO updateUserAddress(Integer userId, Integer addressId, AddressRequestDTO addressRequest) {
        Address existingAddress = addressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found with id: " + addressId));

        if (!existingAddress.getUser().getUserId().equals(userId)) {
            throw new SecurityException("Address does not belong to this user.");
        }

        existingAddress.setAddressline(addressRequest.addressline());
        existingAddress.setCity(addressRequest.city());
        existingAddress.setPincode(addressRequest.pincode());
        existingAddress.setState(addressRequest.state());
        
        return convertToAddressDTO(addressRepository.save(existingAddress));
    }

    @Override
    @Transactional
    public void deleteUserAddress(Integer userId, Integer addressId) {
        Address addressToDelete = addressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found with id: " + addressId));
        
        if (!addressToDelete.getUser().getUserId().equals(userId)) {
            throw new SecurityException("Address does not belong to this user.");
        }
        
        addressRepository.delete(addressToDelete);
    }
    
  
    
    // --- Private Helper Methods ---

    private UserResponseDTO convertToUserDTO(User user) {
        // ✅ FIX: Removed user.getPassword() to prevent leaking sensitive data.
        return new UserResponseDTO(
            user.getUserId(),
            user.getUsername(),
            user.getPhoneNo(),
            user.getEmail(),
            user.getLoyaltyPoints(),
            user.getLoyalty(),
            user.getAddresses()
        );
    }

    private AddressResponseDTO convertToAddressDTO(Address address) {
        return new AddressResponseDTO(
            address.getAddressId(),
            address.getAddressline(),
            address.getCity(),
            address.getPincode(),
            address.getState()
        );
    }
}