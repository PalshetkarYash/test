package com.example.project.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "product_master")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "prod_name", nullable = false)
    private String prodName;
    
    @Column(name = "prod_sdesc", length = 500)
    private String prodSdesc;

    @Lob // Better for TEXT columns
    @Column(name = "prod_bdesc")
    private String prodBdesc;

    @Column(name = "mrp_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal mrpPrice;

    @Column(name = "loyalty_points", precision = 10, scale = 2)
    private BigDecimal loyaltyPoints;
    
    @Column(name = "product_img", length = 2048)
    private String productImg;
    
    @Column(name = "loyal_price", precision = 10, scale = 2)
    private BigDecimal loyalPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ctg_master_id", nullable = false)
    private Category category;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<ProductDetail> details = new ArrayList<>();

    // Getters and Setters
    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public String getProdName() { return prodName; }
    public void setProdName(String prodName) { this.prodName = prodName; }
    public String getProdSdesc() { return prodSdesc; }
    public void setProdSdesc(String prodSdesc) { this.prodSdesc = prodSdesc; }
    public String getProdBdesc() { return prodBdesc; }
    public void setProdBdesc(String prodBdesc) { this.prodBdesc = prodBdesc; }
    public BigDecimal getMrpPrice() { return mrpPrice; }
    public void setMrpPrice(BigDecimal mrpPrice) { this.mrpPrice = mrpPrice; }
    public BigDecimal getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(BigDecimal loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    public String getProductImg() { return productImg; }
    public void setProductImg(String productImg) { this.productImg = productImg; }
    public BigDecimal getLoyalPrice() { return loyalPrice; }
    public void setLoyalPrice(BigDecimal loyalPrice) { this.loyalPrice = loyalPrice; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public List<ProductDetail> getDetails() { return details; }
    public void setDetails(List<ProductDetail> details) { this.details = details; }
}