package com.example.project.controller;

import com.example.project.dto.AuthRequestDTO;
import com.example.project.dto.AuthResponseDTO;
import com.example.project.dto.UpdateUserDTO;
import com.example.project.dto.CreateUserRequestDTO;
import com.example.project.dto.UserResponseDTO;
import com.example.project.service.JwtService;
import com.example.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.example.project.model.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
    @Autowired
    private UserService userService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody CreateUserRequestDTO request) {
        return new ResponseEntity<>(userService.createUser(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> authenticateAndGetToken(@Valid @RequestBody AuthRequestDTO authRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password())
        );

        // If authentication is successful, the principal is the UserDetails object.
        // We can pass this directly to the JWT service to generate the token.
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }
    
    
    @GetMapping("/profile")
    public ResponseEntity<UserResponseDTO> getUserProfile(@AuthenticationPrincipal User currentUser) {
        // The @AuthenticationPrincipal provides the full User object directly.
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(userService.getUserByUsername(currentUser.getUsername()));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserResponseDTO> updateUserProfile(@AuthenticationPrincipal User currentUser, @Valid @RequestBody UpdateUserDTO userDetails) {
        UserResponseDTO updatedUser = userService.updateUser(currentUser.getUserId(), userDetails);
        return ResponseEntity.ok(updatedUser);
    }
}