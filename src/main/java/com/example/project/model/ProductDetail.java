package com.example.project.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "prod_detail_master")
public class ProductDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prod_dtl_id")
    private Integer prodDtlId;

    @Lob // Better for TEXT columns
    @Column(name = "config_dtls")
    private String configDtls;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    @JsonIgnore
    private Product product;
    
    @ManyToOne(fetch = FetchType.EAGER) // Eager fetch for easy name access
    @JoinColumn(name = "config_id", nullable = false)
    private Config config;

    // Getters and Setters
    public Integer getProdDtlId() { return prodDtlId; }
    public void setProdDtlId(Integer prodDtlId) { this.prodDtlId = prodDtlId; }
    public String getConfigDtls() { return configDtls; }
    public void setConfigDtls(String configDtls) { this.configDtls = configDtls; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public Config getConfig() { return config; }
    public void setConfig(Config config) { this.config = config; }
}