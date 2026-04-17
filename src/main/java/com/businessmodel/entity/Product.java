package com.businessmodel.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @Column(name = "productCode")
    private String productCode;

    @Column(name = "productName")
    private String productName;

    @OneToMany(mappedBy = "product")
    private List<OrderDetail> orderDetails;

    @ManyToOne
    @JoinColumn(name = "productLine", referencedColumnName = "productLine")
    private ProductLine productLine;

    @Column(name = "productScale")
    private String productScale;

    @Column(name = "productVendor")
    private String productVendor;

    @Column(name = "productDescription")
    private String productDesc;

    @Column(name = "quantityInStock")
    private Short quantityInStock;

    @Column(name = "buyPrice")
    private BigDecimal buyPrice;

    @Column(name = "MSRP")
    private BigDecimal msrp;

    // No-args constructor
    public Product() {}

    // All-args constructor
    public Product(String productCode, String productName, List<OrderDetail> orderDetails,
                   ProductLine productLine, String productScale, String productVendor,
                   String productDesc, Short quantityInStock, BigDecimal buyPrice, BigDecimal msrp) {
        this.productCode = productCode;
        this.productName = productName;
        this.orderDetails = orderDetails;
        this.productLine = productLine;
        this.productScale = productScale;
        this.productVendor = productVendor;
        this.productDesc = productDesc;
        this.quantityInStock = quantityInStock;
        this.buyPrice = buyPrice;
        this.msrp = msrp;
    }

    // Getters
    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public List<OrderDetail> getOrderDetails() { return orderDetails; }
    public ProductLine getProductLine() { return productLine; }
    public String getProductScale() { return productScale; }
    public String getProductVendor() { return productVendor; }
    public String getProductDesc() { return productDesc; }
    public Short getQuantityInStock() { return quantityInStock; }
    public BigDecimal getBuyPrice() { return buyPrice; }
    public BigDecimal getMsrp() { return msrp; }

    // Setters
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setOrderDetails(List<OrderDetail> orderDetails) { this.orderDetails = orderDetails; }
    public void setProductLine(ProductLine productLine) { this.productLine = productLine; }
    public void setProductScale(String productScale) { this.productScale = productScale; }
    public void setProductVendor(String productVendor) { this.productVendor = productVendor; }
    public void setProductDesc(String productDesc) { this.productDesc = productDesc; }
    public void setQuantityInStock(Short quantityInStock) { this.quantityInStock = quantityInStock; }
    public void setBuyPrice(BigDecimal buyPrice) { this.buyPrice = buyPrice; }
    public void setMsrp(BigDecimal msrp) { this.msrp = msrp; }
}