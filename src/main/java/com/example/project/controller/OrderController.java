//package com.example.project.controller;
//
//import com.example.project.dto.CreateOrderRequest;
//import com.example.project.dto.OrderDTO;
//import com.example.project.dto.UpdateOrderStatusDTO;
//import com.example.project.service.OrderService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/orders")
//public class OrderController {
//
//    @Autowired
//    private OrderService orderService;
//
//    @PostMapping
//    public ResponseEntity<OrderDTO> createOrder(@RequestBody CreateOrderRequest request) {
//        OrderDTO newOrder = orderService.createOrder(request);
//        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
//    }
//    
//    @GetMapping("/user/{userId}")
//    public ResponseEntity<List<OrderDTO>> getOrdersForUser(@PathVariable Integer userId) {
//        return ResponseEntity.ok(orderService.getOrdersForUser(userId));
//    }
//    
//    @GetMapping("/{orderId}")
//    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Integer orderId) {
//        return orderService.getOrderById(orderId)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//    
//
//    @PatchMapping("/{orderId}/status")
//    public ResponseEntity<OrderDTO> updateOrderStatus(
//        @PathVariable Integer orderId,
//        @RequestBody UpdateOrderStatusDTO statusUpdate) {
//            
//    OrderDTO updatedOrder = orderService.updateOrderStatus(orderId, statusUpdate.newStatus());
//    return ResponseEntity.ok(updatedOrder);
//}
//}