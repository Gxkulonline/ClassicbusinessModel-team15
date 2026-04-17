package com.businessmodel.dto;

import java.math.BigDecimal;
import com.businessmodel.entity.ProductLine;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class ProductDto {
    @NotBlank(message = "Product code is required")
    private String productCode;
    @NotBlank(message = "Product name is required")
    private String productName;
    @NotBlank(message = "Product line is required")
    private ProductLine productLine;
    @NotBlank(message = "Product scale is required")
    private String productScale;
    @NotBlank(message = "Product vendor is required")	
    private String productVendor;
    private String productDesc;
    @NotNull(message = "Quantity is required")
    private Short quantityInStock;
    @NotNull(message = "Buy price is required")
    private BigDecimal buyPrice;
    @NotNull(message = "MSRP is required")
    private BigDecimal msrp;
    public ProductDto() {}
    // All-args constructor
    public ProductDto(String productCode, String productName, ProductLine productLine, String productScale,
                      String productVendor, Short quantityInStock, BigDecimal buyPrice, BigDecimal msrp, String productDesc) {
        this.productCode = productCode;
        this.productName = productName;
        this.productLine = productLine;
        this.productScale = productScale;
        this.productVendor = productVendor;
        this.quantityInStock = quantityInStock;
        this.buyPrice = buyPrice;
        this.msrp = msrp;
        this.productDesc = productDesc;
    }
    // Builder
    public static ProductDtoBuilder builder() 
    { 
    	return new ProductDtoBuilder();
    }
    public static class ProductDtoBuilder {
        private String productCode;
        private String productName;
        private ProductLine productLine;
        private String productScale;
        private String productVendor;
        private Short quantityInStock;
        private BigDecimal buyPrice;
        private BigDecimal msrp;
        private String productDesc;
        public ProductDtoBuilder productCode(String productCode) { this.productCode = productCode; return this; }
        public ProductDtoBuilder productName(String productName) { this.productName = productName; return this; }
        public ProductDtoBuilder productLine(ProductLine productLine) { this.productLine = productLine; return this; }
        public ProductDtoBuilder productScale(String productScale) { this.productScale = productScale; return this; }
        public ProductDtoBuilder productVendor(String productVendor) { this.productVendor = productVendor; return this; }
        public ProductDtoBuilder quantityInStock(Short quantityInStock) { this.quantityInStock = quantityInStock; return this; }
        public ProductDtoBuilder buyPrice(BigDecimal buyPrice) { this.buyPrice = buyPrice; return this; }
        public ProductDtoBuilder msrp(BigDecimal msrp) { this.msrp = msrp; return this; }
        public ProductDtoBuilder productDesc(String productDesc) { this.productDesc = productDesc; return this; }
        public ProductDto build() {
            return new ProductDto(productCode, productName, productLine, productScale,
                                  productVendor, quantityInStock, buyPrice, msrp, productDesc);
        }
    }
    // Getters
    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public ProductLine getProductLine() { return productLine; }
    public String getProductScale() { return productScale; }
    public String getProductVendor() { return productVendor; }
    public Short getQuantityInStock() { return quantityInStock; }
    public BigDecimal getBuyPrice() { return buyPrice; }
    public BigDecimal getMsrp() { return msrp; }
    public String getProductDesc() { return productDesc; }
    // Setters
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setProductLine(ProductLine productLine) { this.productLine = productLine; }
    public void setProductScale(String productScale) { this.productScale = productScale; }
    public void setProductVendor(String productVendor) { this.productVendor = productVendor; }
    public void setQuantityInStock(Short quantityInStock) { this.quantityInStock = quantityInStock; }
    public void setBuyPrice(BigDecimal buyPrice) { this.buyPrice = buyPrice; }
    public void setMsrp(BigDecimal msrp) { this.msrp = msrp; }
}