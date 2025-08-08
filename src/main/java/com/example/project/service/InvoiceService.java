package com.example.project.service;

import com.example.project.dto.InvoiceDTO;
import com.example.project.model.InvoiceStatus; // Add import
import java.time.LocalDate; // Add import
import com.example.project.model.Order;
import java.util.List;
import java.util.Optional;

public interface InvoiceService {
    // This method will be called by the OrderService
    void generateInvoiceForOrder(Order order);
    List<InvoiceDTO> searchInvoices(Integer userId, InvoiceStatus status, LocalDate startDate, LocalDate endDate);
    List<InvoiceDTO> getInvoicesForUser(Integer userId);
    Optional<InvoiceDTO> getInvoiceByIdForUser(Integer invoiceId, Integer userId);
    InvoiceDTO updateInvoiceStatus(Integer invoiceId, String newStatus);
    byte[] generateInvoicePdfForUser(Integer invoiceId, Integer userId);
}