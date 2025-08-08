package com.example.project.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "cart_master")
public class CartMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    private Integer cartId;

    // ✅ FIX: Changed from Integer userId to a proper User object relationship
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "cart_dt", nullable = false)
    private LocalDate cartDt;

    @Column(name = "cart_t_amt", nullable = false)
    private BigDecimal cartTAmt;

    @Column(name = "tax", nullable = false)
    private BigDecimal tax;

    @Column(name = "payable_amt", nullable = false)
    private BigDecimal payableAmt;

    @OneToMany(mappedBy = "cartMaster", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<CartDetails> cartDetails = new ArrayList<>();

	public Integer getCartId() {
		return cartId;
	}

	public void setCartId(Integer cartId) {
		this.cartId = cartId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public LocalDate getCartDt() {
		return cartDt;
	}

	public void setCartDt(LocalDate cartDt) {
		this.cartDt = cartDt;
	}

	public BigDecimal getCartTAmt() {
		return cartTAmt;
	}

	public void setCartTAmt(BigDecimal cartTAmt) {
		this.cartTAmt = cartTAmt;
	}

	public BigDecimal getTax() {
		return tax;
	}

	public void setTax(BigDecimal tax) {
		this.tax = tax;
	}

	public BigDecimal getPayableAmt() {
		return payableAmt;
	}

	public void setPayableAmt(BigDecimal payableAmt) {
		this.payableAmt = payableAmt;
	}

	public List<CartDetails> getCartDetails() {
		return cartDetails;
	}

	public void setCartDetails(List<CartDetails> cartDetails) {
		this.cartDetails = cartDetails;
	}
}