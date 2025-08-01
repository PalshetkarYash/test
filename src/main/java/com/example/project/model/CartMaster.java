//package com.example.project.model;
//
//import jakarta.persistence.*;
//import lombok.Data;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//@Data // Lombok annotation for getters, setters, toString, etc.
//@Entity
//@Table(name = "cart_master")
//public class CartMaster {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(name = "cart_id")
//    private Integer cartId;
//
//    @Column(name = "cart_dt", nullable = false)
//    private LocalDate cartDt;
//
//    @Column(name = "user_id", nullable = false)
//    private Integer userId;
//
//    public Integer getCartId() {
//		return cartId;
//	}
//
//	public void setCartId(Integer cartId) {
//		this.cartId = cartId;
//	}
//
//	public LocalDate getCartDt() {
//		return cartDt;
//	}
//
//	public void setCartDt(LocalDate cartDt) {
//		this.cartDt = cartDt;
//	}
//
//	public Integer getUserId() {
//		return userId;
//	}
//
//	public void setUserId(Integer userId) {
//		this.userId = userId;
//	}
//
//	public BigDecimal getCartTAmt() {
//		return cartTAmt;
//	}
//
//	public void setCartTAmt(BigDecimal cartTAmt) {
//		this.cartTAmt = cartTAmt;
//	}
//
//	public BigDecimal getTax() {
//		return tax;
//	}
//
//	public void setTax(BigDecimal tax) {
//		this.tax = tax;
//	}
//
//	public BigDecimal getPayableAmt() {
//		return payableAmt;
//	}
//
//	public void setPayableAmt(BigDecimal payableAmt) {
//		this.payableAmt = payableAmt;
//	}
//
//	public List<CartDetails> getCartDetails() {
//		return cartDetails;
//	}
//
//	public void setCartDetails(List<CartDetails> cartDetails) {
//		this.cartDetails = cartDetails;
//	}
//
//	@Column(name = "cart_t_amt", nullable = false)
//    private BigDecimal cartTAmt;
//
//    @Column(name = "tax", nullable = false)
//    private BigDecimal tax;
//
//    @Column(name = "payable_amt", nullable = false)
//    private BigDecimal payableAmt;
//
//    // This defines the relationship: one cart has many detail lines.
//    // 'mappedBy' indicates that the CartDetails entity owns the relationship.
//    // 'cascade = CascadeType.ALL' means operations (save, delete) on CartMaster will cascade to CartDetails.
//    @OneToMany(mappedBy = "cartMaster", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
//    private List<CartDetails> cartDetails = new ArrayList<>();
//}