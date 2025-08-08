package com.example.project.service;

import com.example.project.dto.OrderDTO;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    List<OrderDTO> getOrdersForUser(Integer userId);
    Optional<OrderDTO> getOrderByIdForUser(Integer orderId, Integer userId);
    OrderDTO updateOrderStatus(Integer orderId, String newStatus);
}