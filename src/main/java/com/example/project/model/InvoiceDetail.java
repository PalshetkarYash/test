package com.example.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data // Using Lombok to generate getters and setters automatically
@Entity
@Table(name = "invoice_detail")
public class InvoiceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "invoice_detail_id")
    private Integer invoiceDetailId;

    // ✅ FIX: Changed from Integer to the Invoice entity object
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    @JsonIgnore
    private Invoice invoice;

    // ✅ FIX: Changed from Integer to the Product entity object
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "mrp_price", nullable = false)
    private Integer mrpPrice;

    @Column(name = "loyal_price", nullable = false)
    private Integer loyalPrice;
    
    @Column(name = "points_earned")
    private Integer pointsEarned;
    
    @Column(name = "final_price")
    private Integer finalPrice;

	public Integer getInvoiceDetailId() {
		return invoiceDetailId;
	}

	public void setInvoiceDetailId(Integer invoiceDetailId) {
		this.invoiceDetailId = invoiceDetailId;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getMrpPrice() {
		return mrpPrice;
	}

	public void setMrpPrice(Integer mrpPrice) {
		this.mrpPrice = mrpPrice;
	}

	public Integer getLoyalPrice() {
		return loyalPrice;
	}

	public void setLoyalPrice(Integer loyalPrice) {
		this.loyalPrice = loyalPrice;
	}

	public Integer getPointsEarned() {
		return pointsEarned;
	}

	public void setPointsEarned(Integer pointsEarned) {
		this.pointsEarned = pointsEarned;
	}

	public Integer getFinalPrice() {
		return finalPrice;
	}

	public void setFinalPrice(Integer finalPrice) {
		this.finalPrice = finalPrice;
	}
}