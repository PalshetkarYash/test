package com.example.project.controller;

import com.example.project.dto.*;
import com.example.project.model.User;
import com.example.project.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/cart") // Represents the current user's cart
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public ResponseEntity<CartDTO> getMyCart(@AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(cartService.getCartForUser(currentUser.getUserId()));
    }

    @PostMapping("/items")
    public ResponseEntity<CartDTO> addItemToCart(
            @Valid @RequestBody AddItemToCartRequest itemRequest,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(cartService.addItemToCart(currentUser.getUserId(), itemRequest));
    }

    @PutMapping("/items/{productId}")
    public ResponseEntity<CartDTO> updateQuantity(
            @PathVariable Integer productId,
            @Valid @RequestBody UpdateQuantityRequest quantityRequest,
            @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(cartService.updateItemQuantity(currentUser.getUserId(), productId, quantityRequest));
    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<CartDTO> removeItemFromCart(@PathVariable Integer productId, @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(cartService.removeItemFromCart(currentUser.getUserId(), productId));
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(@AuthenticationPrincipal User currentUser) {
        cartService.clearCart(currentUser.getUserId());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkout")
    public ResponseEntity<OrderDTO> checkout(@Valid @RequestBody CheckoutRequest request, @AuthenticationPrincipal User currentUser) {
        OrderDTO newOrder = cartService.checkout(currentUser.getUserId(), request);

        // Build the location URI of the newly created order resource
        URI location = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/api/orders/{orderId}")
                .buildAndExpand(newOrder.id())
                .toUri();

        // Return 201 Created with the location header and the new order in the body
        return ResponseEntity.created(location).body(newOrder);
    }
}