//package com.example.project.service;
//
//import com.example.project.dto.CreateOrderRequest;
//import com.example.project.dto.OrderDTO;
//import com.example.project.model.*;
//import com.example.project.repository.*;
//import jakarta.persistence.EntityNotFoundException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import java.math.BigDecimal;
//import java.sql.Timestamp;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//@Service
//public class OrderServiceImpl implements OrderService {
//
//    @Autowired private OrderRepository orderRepository;
//    @Autowired private UserRepository userRepository;
//    @Autowired private ProductRepository productRepository;
//    
//    @Autowired private InvoiceService invoiceService; // ✅ CHANGE 1: Inject InvoiceService
//
//    @Override
//    @Transactional
//    public OrderDTO createOrder(CreateOrderRequest request) {
//        User user = userRepository.findById(request.getUserId())
//                .orElseThrow(() -> new EntityNotFoundException("User not found"));
//
//        Order order = new Order();
//        order.setUser(user);
//        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
//        order.setOrderStatus(OrderStatus.Placed);
//        order.setShippingAddress(request.getShippingAddress());
//
//        BigDecimal totalAmount = BigDecimal.ZERO;
//
//        for (CreateOrderRequest.ItemRequest itemReq : request.getItems()) {
//            Product product = productRepository.findById(itemReq.getProductId())
//                    .orElseThrow(() -> new EntityNotFoundException("Product not found: " + itemReq.getProductId()));
//            
//            OrderDetail detail = new OrderDetail();
//            detail.setOrder(order);
//            detail.setProduct(product);
//            detail.setQuantity(itemReq.getQuantity());
//            
//            detail.setMrpPrice(product.getMrpPrice().intValue());
//            int loyalPrice = Optional.ofNullable(product.getLoyalPrice()).orElse(product.getMrpPrice()).intValue();
//            detail.setLoyalPrice(loyalPrice);
//            
//            int points = Optional.ofNullable(product.getLoyaltyPoints()).orElse(BigDecimal.ZERO).intValue();
//            detail.setPointsEarned(points * itemReq.getQuantity());
//            int finalPrice = loyalPrice * itemReq.getQuantity();
//            detail.setFinalPrice(finalPrice);
//
//            order.getDetails().add(detail);
//            totalAmount = totalAmount.add(BigDecimal.valueOf(finalPrice));
//        }
//
//        order.setTotalAmount(totalAmount);
//        
//        Order savedOrder = orderRepository.save(order);
//
//        // ✅ CHANGE 2: Generate the invoice after the order is saved
//        invoiceService.generateInvoiceForOrder(savedOrder);
//        
//        return convertToDTO(savedOrder);
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public List<OrderDTO> getOrdersForUser(Integer userId) {
//        return orderRepository.findByUser_UserIdOrderByOrderDateDesc(userId).stream()
//                .map(this::convertToDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    @Transactional(readOnly = true)
//    public Optional<OrderDTO> getOrderById(Integer orderId) {
//        return orderRepository.findById(orderId).map(this::convertToDTO);
//    }
//    
//    @Override
//    @Transactional
//    public OrderDTO updateOrderStatus(Integer orderId, String newStatus) {
//        Order order = orderRepository.findById(orderId)
//                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));
//
//        try {
//            OrderStatus statusEnum = OrderStatus.valueOf(newStatus);
//            order.setOrderStatus(statusEnum);
//        } catch (IllegalArgumentException e) {
//            throw new IllegalArgumentException("Invalid status value: " + newStatus);
//        }
//        
//        Order updatedOrder = orderRepository.save(order);
//        return convertToDTO(updatedOrder);
//    }
//
//    
//    private OrderDTO convertToDTO(Order order) {
//        List<OrderDTO.OrderDetailDTO> detailDTOs = order.getDetails().stream()
//            .map(detail -> new OrderDTO.OrderDetailDTO(
//                detail.getProduct().getProdName(),
//                detail.getQuantity(),
//                detail.getFinalPrice()
//            )).collect(Collectors.toList());
//            
//        return new OrderDTO(
//            order.getOrderId(),
//            order.getOrderDate(),
//            order.getOrderStatus().name(),
//            order.getTotalAmount(),
//            order.getShippingAddress(),
//            detailDTOs
//        );
//    }
//}