package com.businessmodel.dto;

import java.math.BigDecimal;

public class OrderDetailDto {

    private String productCode;
    private String productName;
    private Integer quantityOrdered;
    private BigDecimal priceEach;

    // No-args constructor
    public OrderDetailDto() {}

    // All-args constructor
    public OrderDetailDto(String productCode, String productName,
                          Integer quantityOrdered, BigDecimal priceEach) {
        this.productCode = productCode;
        this.productName = productName;
        this.quantityOrdered = quantityOrdered;
        this.priceEach = priceEach;
    }

    // Builder
    public static OrderDetailDtoBuilder builder() { return new OrderDetailDtoBuilder(); }

    public static class OrderDetailDtoBuilder {
        private String productCode;
        private String productName;
        private Integer quantityOrdered;
        private BigDecimal priceEach;

        public OrderDetailDtoBuilder productCode(String productCode) { this.productCode = productCode; return this; }
        public OrderDetailDtoBuilder productName(String productName) { this.productName = productName; return this; }
        public OrderDetailDtoBuilder quantityOrdered(Integer quantityOrdered) { this.quantityOrdered = quantityOrdered; return this; }
        public OrderDetailDtoBuilder priceEach(BigDecimal priceEach) { this.priceEach = priceEach; return this; }

        public OrderDetailDto build() {
            return new OrderDetailDto(productCode, productName, quantityOrdered, priceEach);
        }
    }

    // Getters
    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public Integer getQuantityOrdered() { return quantityOrdered; }
    public BigDecimal getPriceEach() { return priceEach; }

    // Setters
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setQuantityOrdered(Integer quantityOrdered) { this.quantityOrdered = quantityOrdered; }
    public void setPriceEach(BigDecimal priceEach) { this.priceEach = priceEach; }
}