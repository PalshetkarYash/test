package com.example.project.service;

import com.example.project.dto.UpdateUserDTO;
import com.example.project.model.Address;
import com.example.project.model.User;
import com.example.project.repository.AddressRepository;
import com.example.project.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Override
    @Transactional
    public User createUser(User user) {
        // ✅ FIX: Set the back-reference from each address to the user before saving.
        // This ensures the user_id foreign key is populated correctly.
        if (user.getAddresses() != null) {
            for (Address address : user.getAddresses()) {
                address.setUser(user);
            }
        }
        return userRepository.save(user);
    }
    
    @Override
    @Transactional
    public Address addAddressToUser(Integer userId, Address address) {
        // Find the user first to ensure they exist.
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
        
        // Set the user on the address and save it.
        address.setUser(user);
        return addressRepository.save(address);
    }

    @Override
    @Transactional
    public Address updateUserAddress(Integer userId, Integer addressId, Address addressDetails) {
        // Find the address and verify it belongs to the correct user.
        Address existingAddress = addressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found with id: " + addressId));

        if (!existingAddress.getUser().getUserId().equals(userId)) {
            throw new SecurityException("Address does not belong to the specified user.");
        }

        // Update the address fields.
        existingAddress.setAddressline(addressDetails.getAddressline());
        existingAddress.setCity(addressDetails.getCity());
        existingAddress.setPincode(addressDetails.getPincode());
        existingAddress.setState(addressDetails.getState());
        
        return addressRepository.save(existingAddress);
    }

    @Override
    @Transactional
    public void deleteUserAddress(Integer userId, Integer addressId) {
        // Find the address and verify it belongs to the correct user before deleting.
        Address addressToDelete = addressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found with id: " + addressId));
        
        if (!addressToDelete.getUser().getUserId().equals(userId)) {
            throw new SecurityException("Address does not belong to the specified user.");
        }
        
        addressRepository.delete(addressToDelete);
    }
    
    @Override
    @Transactional
    public User updateUser(Integer userId, UpdateUserDTO userDetails) {
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));

        // Update fields only if new values are provided in the DTO.
        if (userDetails.username() != null) {
            existingUser.setUsername(userDetails.username());
        }
        if (userDetails.phoneNo() != null) {
            existingUser.setPhoneNo(userDetails.phoneNo());
        }
        if (userDetails.email() != null) {
            existingUser.setEmail(userDetails.email());
        }
        if (userDetails.password() != null) {
        	existingUser.setPassword(userDetails.password());
        }
        if (userDetails.loyaltyPoints() != null ) {
        	existingUser.setLoyaltyPoints(userDetails.loyaltyPoints());
        }
        if(userDetails.loyalty() != null ) {
        	existingUser.setLoyalty(userDetails.loyalty());
        }
        return userRepository.save(existingUser);
        
    }

    // --- Read methods (no changes needed, but included for completeness) ---

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserById(Integer userId) {
        return userRepository.findById(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}