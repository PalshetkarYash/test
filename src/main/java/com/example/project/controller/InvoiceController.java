//package com.example.project.controller;
//
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.MediaType;
//import com.example.project.dto.InvoiceDTO;
//import com.example.project.dto.UpdateInvoiceStatusDTO;
//import com.example.project.service.InvoiceService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//import com.example.project.model.InvoiceStatus; // Add import
//import org.springframework.format.annotation.DateTimeFormat; // Add import
//import java.time.LocalDate; // Add import
//
//@RestController
//@RequestMapping("/api/invoices")
//public class InvoiceController {
//
//    @Autowired
//    private InvoiceService invoiceService;
//
//    @GetMapping("/user/{userId}")
//    public ResponseEntity<List<InvoiceDTO>> getInvoicesForUser(@PathVariable Integer userId) {
//        return ResponseEntity.ok(invoiceService.getInvoicesForUser(userId));
//    }
//    
//
//    @PatchMapping("/{invoiceId}/status")
//    public ResponseEntity<InvoiceDTO> updateInvoiceStatus(
//        @PathVariable Integer invoiceId,
//        @RequestBody UpdateInvoiceStatusDTO statusUpdate) {
//            
//    InvoiceDTO updatedInvoice = invoiceService.updateInvoiceStatus(invoiceId, statusUpdate.newStatus());
//    return ResponseEntity.ok(updatedInvoice);
//    }
//    
//
//@GetMapping("/search")
//public ResponseEntity<List<InvoiceDTO>> searchInvoices(
//        @RequestParam(required = false) Integer userId,
//        @RequestParam(required = false) InvoiceStatus status,
//        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
//        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
//            
//    List<InvoiceDTO> invoices = invoiceService.searchInvoices(userId, status, startDate, endDate);
//    return ResponseEntity.ok(invoices);
//}
//
//
//@GetMapping("/{invoiceId}/pdf")
//public ResponseEntity<byte[]> downloadInvoicePdf(@PathVariable Integer invoiceId) {
//    byte[] pdfBytes = invoiceService.generateInvoicePdf(invoiceId);
//
//    HttpHeaders headers = new HttpHeaders();
//    headers.setContentType(MediaType.APPLICATION_PDF);
//    headers.setContentDispositionFormData("attachment", "invoice-" + invoiceId + ".pdf");
//
//    return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
//}
//    
//    @GetMapping("/{invoiceId}")
//    public ResponseEntity<InvoiceDTO> getInvoiceById(@PathVariable Integer invoiceId) {
//        return invoiceService.getInvoiceById(invoiceId)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//}