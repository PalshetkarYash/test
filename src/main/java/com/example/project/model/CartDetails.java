//package com.example.project.model;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//import lombok.Data;
//import java.math.BigDecimal;
//
//@Data
//@Entity
//@Table(name = "cart_details")
//public class CartDetails {
//
//    public Integer getCartDId() {
//		return cartDId;
//	}
//
//	public void setCartDId(Integer cartDId) {
//		this.cartDId = cartDId;
//	}
//
//	public Integer getProductId() {
//		return productId;
//	}
//
//	public void setProductId(Integer productId) {
//		this.productId = productId;
//	}
//
//	public Integer getQuantity() {
//		return quantity;
//	}
//
//	public void setQuantity(Integer quantity) {
//		this.quantity = quantity;
//	}
//
//	public BigDecimal getMrp() {
//		return mrp;
//	}
//
//	public void setMrp(BigDecimal mrp) {
//		this.mrp = mrp;
//	}
//
//	public BigDecimal getLoyalPrice() {
//		return loyalPrice;
//	}
//
//	public void setLoyalPrice(BigDecimal loyalPrice) {
//		this.loyalPrice = loyalPrice;
//	}
//
//	public Integer getLoyaltyPoints() {
//		return loyaltyPoints;
//	}
//
//	public void setLoyaltyPoints(Integer loyaltyPoints) {
//		this.loyaltyPoints = loyaltyPoints;
//	}
//
//	public CartMaster getCartMaster() {
//		return cartMaster;
//	}
//
//	public void setCartMaster(CartMaster cartMaster) {
//		this.cartMaster = cartMaster;
//	}
//
//	@Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "cart_d_id")
//    private Integer cartDId;
//
//    @Column(name = "product_id", nullable = false)
//    private Integer productId;
//
//    @Column(name = "quantity", nullable = false)
//    private Integer quantity;
//
//    @Column(name = "mrp", nullable = false)
//    private BigDecimal mrp;
//
//    @Column(name = "loyal_price", nullable = false)
//    private BigDecimal loyalPrice;
//
//    @Column(name = "loyalty_points", nullable = false)
//    private Integer loyaltyPoints;
//    
//    // This defines the relationship: many detail lines belong to one cart.
//    // FetchType.LAZY is used for performance, so the cart isn't loaded unless needed.
//    // @JsonIgnore is CRUCIAL to prevent infinite loops during JSON serialization.
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "cart_id", nullable = false)
//    @JsonIgnore
//    private CartMaster cartMaster;
//}