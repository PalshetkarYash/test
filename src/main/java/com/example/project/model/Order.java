//package com.example.project.model;
//
//import jakarta.persistence.*;
//import java.math.BigDecimal;
//import java.sql.Timestamp;
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "orders")
//public class Order {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "order_id")
//    private Integer orderId;
//
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id", nullable = false)
//    private Integer userId;
//
//    @Column(name = "order_date", nullable = false)
//    private Timestamp orderDate;
//
//    @Column(columnDefinition = "TEXT")
//    private String shippingAddress;
//
//    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
//    private BigDecimal totalAmount;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "order_status", nullable = false)
//    private OrderStatus orderStatus;
//
//    @OneToMany(mappedBy = "orderId", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<OrderDetail> details = new ArrayList<>();
//
//	public Integer getOrderId() {
//		return orderId;
//	}
//
//	public void setOrderId(Integer orderId) {
//		this.orderId = orderId;
//	}
//
//	public Integer getUser() {
//		return userId;
//	}
//
//	public void setUser(Integer userId) {
//		this.userId = userId;
//	}
//
//	public Timestamp getOrderDate() {
//		return orderDate;
//	}
//
//	public void setOrderDate(Timestamp orderDate) {
//		this.orderDate = orderDate;
//	}
//
//	public String getShippingAddress() {
//		return shippingAddress;
//	}
//
//	public void setShippingAddress(String shippingAddress) {
//		this.shippingAddress = shippingAddress;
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
//	public OrderStatus getOrderStatus() {
//		return orderStatus;
//	}
//
//	public void setOrderStatus(OrderStatus orderStatus) {
//		this.orderStatus = orderStatus;
//	}
//
//	public List<OrderDetail> getDetails() {
//		return details;
//	}
//
//	public void setDetails(List<OrderDetail> details) {
//		this.details = details;
//	}
//    
//    // Getters and Setters...
//}