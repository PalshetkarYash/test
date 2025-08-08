package com.example.project.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "username", unique = true)
    private String username;

    @Column(name = "phone_no")
    private String phoneNo;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "loyalty_points")
    private Integer loyaltyPoints;

    @Enumerated(EnumType.STRING)
    @Column(name = "loyalty", nullable = false)
    private LoyaltyStatus loyalty;
    
    @Column(name = "role", nullable = false)
    private String role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Address> addresses = new ArrayList<>();

    // Getters and Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Integer getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(Integer loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    public LoyaltyStatus getLoyalty() { return loyalty; }
    public void setLoyalty(LoyaltyStatus loyalty) { this.loyalty = loyalty; }
    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }
    
    
 // ✅ NEW: Methods required by the UserDetails interface
    
//    after
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // ✅ 2. UPDATE THIS METHOD to use the new role field
        return Collections.singletonList(new SimpleGrantedAuthority(this.role));
    }
    
    
    ///before 
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        // For simplicity, we'll assign a default "USER" role.
//        // You can make this more complex later by adding a Role entity.
//        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
//    }

    // The getPassword() and getUsername() methods are already correctly implemented.

    @Override
    public boolean isAccountNonExpired() {
        return true; // Or add logic for account expiration
    }

    public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
    public boolean isAccountNonLocked() {
        return true; // Or add logic for account locking
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Or add logic for password expiration
    }

    @Override
    public boolean isEnabled() {
        return true; // Or add a field to your User entity to disable users
    }
}
