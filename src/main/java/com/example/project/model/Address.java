package com.example.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "Address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Integer addressId;

    @Column(name = "addressline")
    private String addressline;

    @Column(name = "city")
    private String city;

    @Column(name = "pincode")
    private Integer pincode;

    @Column(name = "state")
    private String state;

    // ✅ FIX: Changed the field type from Integer to the User entity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    // Getters and Setters
    public Integer getAddressId() { return addressId; }
    public void setAddressId(Integer addressId) { this.addressId = addressId; }
    public String getAddressline() { return addressline; }
    public void setAddressline(String addressline) { this.addressline = addressline; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Integer getPincode() { return pincode; }
    public void setPincode(Integer pincode) { this.pincode = pincode; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    
    // ✅ FIX: Updated the getter and setter for the User object
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
}