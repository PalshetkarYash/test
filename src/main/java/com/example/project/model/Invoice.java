//package com.example.project.model;
//
//import jakarta.persistence.*;
//import java.math.BigDecimal;
//import java.sql.Timestamp;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "invoice")
//public class Invoice {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "invoice_id")
//    private Integer invoiceId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id")
//    private User user;
//
//    @Column(name = "invoice_date", nullable = false)
//    private Timestamp invoiceDate;
//
//    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
//    private BigDecimal totalAmount;
//    
//    @Column(name = "tax_amount", nullable = false, precision = 10, scale = 2)
//    private BigDecimal taxAmount;
//
//    @Column(name = "payable_amount", nullable = false, precision = 10, scale = 2)
//    private BigDecimal payableAmount;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "status", nullable = false)
//    private InvoiceStatus status;
//
//    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<InvoiceDetail> details = new ArrayList<>();
//
//	public Integer getInvoiceId() {
//		return invoiceId;
//	}
//
//	public void setInvoiceId(Integer invoiceId) {
//		this.invoiceId = invoiceId;
//	}
//
//	public User getUser() {
//		return user;
//	}
//
//	public void setUser(User user) {
//		this.user = user;
//	}
//
//	public Timestamp getInvoiceDate() {
//		return invoiceDate;
//	}
//
//	public void setInvoiceDate(Timestamp invoiceDate) {
//		this.invoiceDate = invoiceDate;
//	}
//
//	public BigDecimal getTotalAmount() {
//		return totalAmount;
//	}
//
//	public void setTotalAmount(BigDecimal totalAmount) {
//		this.totalAmount = totalAmount;
//	}
//
//	public BigDecimal getTaxAmount() {
//		return taxAmount;
//	}
//
//	public void setTaxAmount(BigDecimal taxAmount) {
//		this.taxAmount = taxAmount;
//	}
//
//	public BigDecimal getPayableAmount() {
//		return payableAmount;
//	}
//
//	public void setPayableAmount(BigDecimal payableAmount) {
//		this.payableAmount = payableAmount;
//	}
//
//	public InvoiceStatus getStatus() {
//		return status;
//	}
//
//	public void setStatus(InvoiceStatus status) {
//		this.status = status;
//	}
//
//	public List<InvoiceDetail> getDetails() {
//		return details;
//	}
//
//	public void setDetails(List<InvoiceDetail> details) {
//		this.details = details;
//	}
//    
//    // Getters and Setters...
//}