//package com.example.project.model;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "invoice_detail")
//public class InvoiceDetail {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "invoice_detail_id")
//    private Integer invoiceDetailId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "invoice_id", nullable = false)
//    @JsonIgnore
//    private Integer invoiceId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "product_id", nullable = false)
//    private Integer productId;
//
//    @Column(nullable = false)
//    private Integer quantity;
//
//    @Column(name = "mrp_price", nullable = false)
//    private Integer mrpPrice;
//    
//    @Column(name = "loyal_price", nullable = false)
//    private Integer loyalPrice;
//    
//    @Column(name = "final_price", nullable = false)
//    private Integer finalPrice; // FIX: Renamed from finalprice
//
//    private Integer pointsEarned;
//    
//    // --- Getters and Setters ---
//    
//    
//    // FIX: Renamed getter and setter to match the field name
//    public Integer getFinalPrice() { return finalPrice; }
//    public Integer getInvoiceDetailId() {
//		return invoiceDetailId;
//	}
//	public void setInvoiceDetailId(Integer invoiceDetailId) {
//		this.invoiceDetailId = invoiceDetailId;
//	}
//	public Integer getInvoiceId() {
//		return invoiceId;
//	}
//	public void setInvoiceId(Integer invoiceId) {
//		this.invoiceId = invoiceId;
//	}
//	public Integer getProductId() {
//		return productId;
//	}
//	public void setProductId(Integer productId) {
//		this.productId = productId;
//	}
//	public Integer getQuantity() {
//		return quantity;
//	}
//	public void setQuantity(Integer quantity) {
//		this.quantity = quantity;
//	}
//	public Integer getMrpPrice() {
//		return mrpPrice;
//	}
//	public void setMrpPrice(Integer mrpPrice) {
//		this.mrpPrice = mrpPrice;
//	}
//	public Integer getLoyalPrice() {
//		return loyalPrice;
//	}
//	public void setLoyalPrice(Integer loyalPrice) {
//		this.loyalPrice = loyalPrice;
//	}
//	public Integer getPointsEarned() {
//		return pointsEarned;
//	}
//	public void setPointsEarned(Integer pointsEarned) {
//		this.pointsEarned = pointsEarned;
//	}
//	public void setFinalPrice(Integer finalPrice) { this.finalPrice = finalPrice; }
//}