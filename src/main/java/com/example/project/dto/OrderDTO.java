//package com.example.project.dto;
//
//import java.math.BigDecimal;
//import java.sql.Timestamp;
//import java.util.List;
//
//public record OrderDTO(
//    Integer orderId,
//    Timestamp orderDate,
//    String orderStatus,
//    BigDecimal totalAmount,
//    String shippingAddress,
//    List<OrderDetailDTO> details
//) {
//
//    // Nested record for the details
//    public record OrderDetailDTO(
//        String productName,
//        int quantity,
//        int finalPrice
//    ) {}
//}