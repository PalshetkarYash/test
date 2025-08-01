//package com.example.project.model;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "order_details")
//public class OrderDetail {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "order_detail_id")
//    private Integer orderDetailId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "order_id", nullable = false)
//    @JsonIgnore
//    private Integer orderId;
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
//    private Integer pointsEarned;
//    
//    private Integer finalPrice;
//    
//    private OrderStatus currentStatus;
//
//	public Integer getOrderDetailId() {
//		return orderDetailId;
//	}
//
//	public void setOrderDetailId(Integer orderDetailId) {
//		this.orderDetailId = orderDetailId;
//	}
//
//	public Integer getOrderId() {
//		return orderId;
//	}
//
//	public void setOrderId(Integer orderId) {
//		this.orderId = orderId;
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
//	public Integer getMrpPrice() {
//		return mrpPrice;
//	}
//
//	public void setMrpPrice(Integer mrpPrice) {
//		this.mrpPrice = mrpPrice;
//	}
//
//	public Integer getLoyalPrice() {
//		return loyalPrice;
//	}
//
//	public void setLoyalPrice(Integer loyalPrice) {
//		this.loyalPrice = loyalPrice;
//	}
//
//	public Integer getFinalPrice() {
//		return finalPrice;
//	}
//
//	public void setFinalPrice(Integer finalPrice) {
//		this.finalPrice = finalPrice;
//	}
//
//	public Integer getPointsEarned() {
//		return pointsEarned;
//	}
//
//	public void setPointsEarned(Integer pointsEarned) {
//		this.pointsEarned = pointsEarned;
//	}
//
//	public OrderStatus getCurrentStatus() {
//		return currentStatus;
//	}
//
//	public void setCurrentStatus(OrderStatus currentStatus) {
//		this.currentStatus = currentStatus;
//	}
//
//	
//    // Getters and Setters...
//}