package com.example.project.controller;

import com.example.project.dto.OrderDTO;
import com.example.project.dto.UpdateOrderStatusDTO;
import com.example.project.model.User;
import com.example.project.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Note: Order creation is handled by the CartController's checkout endpoint (`POST /api/cart/checkout`)
    // to ensure orders are created from a valid cart.

    @GetMapping
    public ResponseEntity<Page<OrderDTO>> getMyOrders(@AuthenticationPrincipal User currentUser, Pageable pageable) {
        return ResponseEntity.ok(orderService.getOrdersForUser(currentUser.getUserId(), pageable));
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> getOrderById(@AuthenticationPrincipal User currentUser, @PathVariable Integer orderId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(orderService.getOrderByIdForUser(orderId, currentUser.getUserId()));
    }

    @PatchMapping("/{orderId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderDTO> updateOrderStatus(
        @PathVariable Integer orderId,
        @Valid @RequestBody UpdateOrderStatusDTO statusUpdate) {
            
    OrderDTO updatedOrder = orderService.updateOrderStatus(orderId, statusUpdate.newStatus());
    return ResponseEntity.ok(updatedOrder);
}

}