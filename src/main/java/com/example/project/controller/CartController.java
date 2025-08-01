//package com.example.project.controller;
//
//import com.example.project.model.CartMaster;
//import com.example.project.service.CartService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/carts")
//public class CartController {
//
//    @Autowired
//    private CartService cartService;
//
//    // Endpoint to create a new, empty cart for a user
//    @PostMapping("/user/{userId}")
//    public ResponseEntity<CartMaster> createCart(@PathVariable Integer userId) {
//        CartMaster newCart = cartService.createNewCart(userId);
//        return ResponseEntity.ok(newCart);
//    }
//
//    // Endpoint to get a cart by its ID
//    @GetMapping("/{cartId}")
//    public ResponseEntity<CartMaster> getCart(@PathVariable Integer cartId) {
//        return cartService.getCartById(cartId)
//                .map(ResponseEntity::ok) // If found, return 200 OK with the cart
//                .orElse(ResponseEntity.notFound().build()); // If not found, return 404 Not Found
//    }
//    
//    
//}