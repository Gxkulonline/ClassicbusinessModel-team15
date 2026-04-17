package com.businessmodel.service;

import com.businessmodel.dto.CustomerDto;
import com.businessmodel.dto.OrderDto;
import com.businessmodel.dto.SupportDto;

import java.util.List;

import org.springframework.data.domain.Page;

public interface CustomerService {

    Page<CustomerDto> getCustomersByCountry(String country, int page, int size);
    List<CustomerDto> getTopCustomers(int page, int size);
    Page<OrderDto> getOrdersByCustomer(Integer customerId, int page, int size);
    List<OrderDto> getOrdersByCustomerIdAndStatus(Integer customerId, String status);
    SupportDto getCustomerSupport(Integer customerId);
    CustomerDto createCustomer(CustomerDto customerDto);
}