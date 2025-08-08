package com.example.project.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import com.example.project.dto.InvoiceDTO;
import com.example.project.dto.UpdateInvoiceStatusDTO;
import com.example.project.model.User;
import jakarta.validation.Valid;
import com.example.project.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import com.example.project.model.InvoiceStatus; // Add import
import org.springframework.format.annotation.DateTimeFormat; // Add import
import java.time.LocalDate; // Add import

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping
    public ResponseEntity<Page<InvoiceDTO>> getMyInvoices(@AuthenticationPrincipal User currentUser, Pageable pageable) {
        return ResponseEntity.ok(invoiceService.getInvoicesForUser(currentUser.getUserId(), pageable));
    }

    @PatchMapping("/{invoiceId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InvoiceDTO> updateInvoiceStatus(
        @PathVariable Integer invoiceId,
        @Valid @RequestBody UpdateInvoiceStatusDTO statusUpdate) {
            
    InvoiceDTO updatedInvoice = invoiceService.updateInvoiceStatus(invoiceId, statusUpdate.newStatus());
    return ResponseEntity.ok(updatedInvoice);
    }

@GetMapping("/search")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<Page<InvoiceDTO>> searchInvoices(
        @RequestParam(required = false) Integer userId,
        @RequestParam(required = false) InvoiceStatus status,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
        Pageable pageable) {
            
    Page<InvoiceDTO> invoices = invoiceService.searchInvoices(userId, status, startDate, endDate, pageable);
    return ResponseEntity.ok(invoices);
}

@GetMapping("/{invoiceId}/pdf")
public ResponseEntity<byte[]> downloadInvoicePdf(@AuthenticationPrincipal User currentUser, @PathVariable Integer invoiceId) {
    byte[] pdfBytes = invoiceService.generateInvoicePdfForUser(invoiceId, currentUser.getUserId());

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_PDF);
    headers.setContentDispositionFormData("attachment", "invoice-" + invoiceId + ".pdf");

    return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
}

    @GetMapping("/{invoiceId}")
    public ResponseEntity<InvoiceDTO> getInvoiceById(@AuthenticationPrincipal User currentUser, @PathVariable Integer invoiceId) {
        // The service now throws ResourceNotFoundException, which is handled by GlobalExceptionHandler.
        return ResponseEntity.ok(invoiceService.getInvoiceByIdForUser(invoiceId, currentUser.getUserId()));
    }
}