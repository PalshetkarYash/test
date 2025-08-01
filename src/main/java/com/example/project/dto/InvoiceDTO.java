//package com.example.project.dto;
//
//import java.math.BigDecimal;
//import java.sql.Timestamp;
//import java.util.List;
//
//public record InvoiceDTO(
//    Integer invoiceId,
//    Timestamp invoiceDate,
//    String status,
//    BigDecimal totalAmount,
//    BigDecimal taxAmount,
//    BigDecimal payableAmount,
//    List<InvoiceDetailDTO> details
//) {
//    // Nested record for the details
//    public record InvoiceDetailDTO(
//        String productName,
//        int quantity,
//        int mrpPrice,
//        int finalPrice
//    ) {}
//}