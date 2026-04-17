package com.businessmodel.dto;

import java.time.LocalDate;

public class OrderDto {

    private Integer orderNumber;
    private LocalDate orderDate;
    private LocalDate requiredDate;
    private LocalDate shippedDate;
    private String status;
    private String comments;

    // No-args constructor
    public OrderDto() {}

    // All-args constructor
    public OrderDto(Integer orderNumber, LocalDate orderDate, LocalDate requiredDate,
                    LocalDate shippedDate, String status, String comments) {
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.requiredDate = requiredDate;
        this.shippedDate = shippedDate;
        this.status = status;
        this.comments = comments;
    }

    // Builder
    public static OrderDtoBuilder builder() { return new OrderDtoBuilder(); }

    public static class OrderDtoBuilder {
        private Integer orderNumber;
        private LocalDate orderDate;
        private LocalDate requiredDate;
        private LocalDate shippedDate;
        private String status;
        private String comments;

        public OrderDtoBuilder orderNumber(Integer orderNumber) { this.orderNumber = orderNumber; return this; }
        public OrderDtoBuilder orderDate(LocalDate orderDate) { this.orderDate = orderDate; return this; }
        public OrderDtoBuilder requiredDate(LocalDate requiredDate) { this.requiredDate = requiredDate; return this; }
        public OrderDtoBuilder shippedDate(LocalDate shippedDate) { this.shippedDate = shippedDate; return this; }
        public OrderDtoBuilder status(String status) { this.status = status; return this; }
        public OrderDtoBuilder comments(String comments) { this.comments = comments; return this; }

        public OrderDto build() {
            return new OrderDto(orderNumber, orderDate, requiredDate, shippedDate, status, comments);
        }
    }

    // Getters
    public Integer getOrderNumber() { return orderNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public LocalDate getRequiredDate() { return requiredDate; }
    public LocalDate getShippedDate() { return shippedDate; }
    public String getStatus() { return status; }
    public String getComments() { return comments; }

    // Setters
    public void setOrderNumber(Integer orderNumber) { this.orderNumber = orderNumber; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public void setRequiredDate(LocalDate requiredDate) { this.requiredDate = requiredDate; }
    public void setShippedDate(LocalDate shippedDate) { this.shippedDate = shippedDate; }
    public void setStatus(String status) { this.status = status; }
    public void setComments(String comments) { this.comments = comments; }
}