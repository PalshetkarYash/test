package com.example.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "cart_details")
public class CartDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_d_id")
    private Integer cartDId;

    // ✅ FIX: Changed from Integer productId to a Product object relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private BigDecimal mrp;

    @Column(name = "loyal_price", nullable = false)
    private BigDecimal loyalPrice;

    @Column(name = "loyalty_points", nullable = false)
    private Integer loyaltyPoints;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    @JsonIgnore
    private CartMaster cartMaster;

	public Integer getCartDId() {
		return cartDId;
	}

	public void setCartDId(Integer cartDId) {
		this.cartDId = cartDId;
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

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public BigDecimal getLoyalPrice() {
		return loyalPrice;
	}

	public void setLoyalPrice(BigDecimal loyalPrice) {
		this.loyalPrice = loyalPrice;
	}

	public Integer getLoyaltyPoints() {
		return loyaltyPoints;
	}

	public void setLoyaltyPoints(Integer loyaltyPoints) {
		this.loyaltyPoints = loyaltyPoints;
	}

	public CartMaster getCartMaster() {
		return cartMaster;
	}

	public void setCartMaster(CartMaster cartMaster) {
		this.cartMaster = cartMaster;
	}
}