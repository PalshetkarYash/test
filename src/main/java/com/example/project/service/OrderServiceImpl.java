package com.example.project.service;

import com.example.project.dto.CreateOrderRequest;
import com.example.project.dto.OrderDTO;
import com.example.project.model.*;
import com.example.project.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    
    // Temporarily commented out to fix startup issue
    // @Autowired
    // private EmailService emailService;

    @Autowired private OrderRepository orderRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;
    
    @Autowired private InvoiceService invoiceService; // ✅ CHANGE 1: Inject InvoiceService

    // The createOrder method is removed as order creation is now handled
    // exclusively by the CartService's checkout process.

    @Override
    @Transactional(readOnly = true)
    public List<OrderDTO> getOrdersForUser(Integer userId) {
        return orderRepository.findByUser_UserIdOrderByOrderDateDesc(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrderDTO> getOrderByIdForUser(Integer orderId, Integer userId) {
        return orderRepository.findById(orderId)
                .filter(order -> order.getUser().getUserId().equals(userId)) // Security check
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional
    public OrderDTO updateOrderStatus(Integer orderId, String newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));

        try {
            OrderStatus statusEnum = OrderStatus.valueOf(newStatus);
            order.setOrderStatus(statusEnum);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid status value: " + newStatus);
        }
        
        Order updatedOrder = orderRepository.save(order);
        return convertToDTO(updatedOrder);
    }

    
    private OrderDTO convertToDTO(Order order) {
        List<OrderDTO.OrderDetailDTO> detailDTOs = order.getDetails().stream()
            .map(detail -> new OrderDTO.OrderDetailDTO(
                detail.getProduct().getProdName(),
                detail.getQuantity(),
                detail.getFinalPrice()
            )).collect(Collectors.toList());
            
        return new OrderDTO(
            order.getOrderId(),
            order.getOrderDate(),
            order.getOrderStatus().name(),
            order.getTotalAmount(),
            order.getShippingAddress(),
            detailDTOs
        );
    }
}