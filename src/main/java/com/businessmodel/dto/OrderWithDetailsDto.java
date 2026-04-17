package com.businessmodel.dto;

import java.time.LocalDate;
import java.util.List;

public class OrderWithDetailsDto {

    private Integer orderNumber;
    private LocalDate orderDate;
    private String status;
    private String customerName;
    private List<OrderDetailDto> orderDetails;

    // No-args constructor
    public OrderWithDetailsDto() {}

    // All-args constructor
    public OrderWithDetailsDto(Integer orderNumber, LocalDate orderDate, String status,
                               String customerName, List<OrderDetailDto> orderDetails) {
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.status = status;
        this.customerName = customerName;
        this.orderDetails = orderDetails;
    }

    // Builder
    public static OrderWithDetailsDtoBuilder builder() { return new OrderWithDetailsDtoBuilder(); }

    public static class OrderWithDetailsDtoBuilder {
        private Integer orderNumber;
        private LocalDate orderDate;
        private String status;
        private String customerName;
        private List<OrderDetailDto> orderDetails;

        public OrderWithDetailsDtoBuilder orderNumber(Integer orderNumber) { this.orderNumber = orderNumber; return this; }
        public OrderWithDetailsDtoBuilder orderDate(LocalDate orderDate) { this.orderDate = orderDate; return this; }
        public OrderWithDetailsDtoBuilder status(String status) { this.status = status; return this; }
        public OrderWithDetailsDtoBuilder customerName(String customerName) { this.customerName = customerName; return this; }
        public OrderWithDetailsDtoBuilder orderDetails(List<OrderDetailDto> orderDetails) { this.orderDetails = orderDetails; return this; }

        public OrderWithDetailsDto build() {
            return new OrderWithDetailsDto(orderNumber, orderDate, status, customerName, orderDetails);
        }
    }

    // Getters
    public Integer getOrderNumber() { return orderNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
    public String getCustomerName() { return customerName; }
    public List<OrderDetailDto> getOrderDetails() { return orderDetails; }

    // Setters
    public void setOrderNumber(Integer orderNumber) { this.orderNumber = orderNumber; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public void setStatus(String status) { this.status = status; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setOrderDetails(List<OrderDetailDto> orderDetails) { this.orderDetails = orderDetails; }
}