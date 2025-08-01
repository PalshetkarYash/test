//package com.example.project.repository;
//
//import com.example.project.model.Invoice;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public interface InvoiceRepository extends JpaRepository<Invoice, Integer>, JpaSpecificationExecutor<Invoice> {
//
//    List<Invoice> findByUser_UserIdOrderByInvoiceDateDesc(Integer userId);
//
//    // ✅ NEW: Efficiently fetches an invoice with all its details for PDF generation and DTO conversion
//    @Query("SELECT i FROM Invoice i JOIN FETCH i.details d JOIN FETCH d.product JOIN FETCH i.user WHERE i.invoiceId = :invoiceId")
//    Optional<Invoice> findByIdWithDetails(@Param("invoiceId") Integer invoiceId);
//}