package com.businessmodel.service.impl;

import com.businessmodel.dto.*;
import com.businessmodel.entity.Customer;
import com.businessmodel.entity.Employee;
import com.businessmodel.entity.Order;
import com.businessmodel.exception.BadRequestException;
import com.businessmodel.exception.BusinessException;
import com.businessmodel.exception.ResourceNotFoundException;
import com.businessmodel.repository.CustomerRepo;
import com.businessmodel.repository.OrderRepo;
import com.businessmodel.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;
    @Autowired
    private OrderRepo orderRepo;

    @Override
    public Page<CustomerDto> getCustomersByCountry(final String country, final int page, final int size) {
        if (country == null || country.isBlank()) {
            throw new BadRequestException("Country cannot be empty");
        }
        if (page < 0 || size <= 0) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        final Pageable pageable = PageRequest.of(page, size);
        final Page<Customer> customerPage = customerRepo.findByCountry(country, pageable);
        return customerPage.map(CustomerServiceImpl::toCustomerDto);
    }

    @Override
    public List<CustomerDto> getTopCustomers(final int page, final int size) {
        if (page < 0 || size <= 0) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        final Pageable pageable = PageRequest.of(page, size);
        final Page<Customer> customerPage = customerRepo.findAllByOrderByCreditLimitDesc(pageable);
        final List<CustomerDto> list = new ArrayList<>();
        for (final Customer c : customerPage.getContent()) {
            list.add(toCustomerDto(c));
        }
        return list;
    }

    @Override
    public CustomerDto createCustomer(final CustomerDto customerDto) {
        if (customerDto == null) {
            throw new BadRequestException("Customer payload is required");
        }
        if (customerDto.getCustomerNumber() == null) {
            throw new BadRequestException("Customer number is required");
        }
        if (customerRepo.existsById(customerDto.getCustomerNumber())) {
            throw new BadRequestException("Customer number already exists: " + customerDto.getCustomerNumber());
        }
        if (customerDto.getCustomerName() == null || customerDto.getCustomerName().isBlank()) {
            throw new BadRequestException("Customer name is required");
        }

        final Customer customer = new Customer();
        customer.setCustomerNumber(customerDto.getCustomerNumber());
        customer.setCustomerName(customerDto.getCustomerName());
        customer.setContactFirstName(customerDto.getContactFirstName());
        customer.setContactLastName(customerDto.getContactLastName());
        customer.setAddressLine1(customerDto.getAddressLine1());
        customer.setAddressLine2(customerDto.getAddressLine2());
        customer.setCity(customerDto.getCity());
        customer.setState(customerDto.getState());
        customer.setPostalCode(customerDto.getPostalCode());
        customer.setCountry(customerDto.getCountry());
        customer.setPhone(customerDto.getPhone());
        customer.setCreditLimit(customerDto.getCreditLimit());

        try {
            final Customer saved = customerRepo.save(customer);
            return new CustomerDto(
                    saved.getCustomerNumber(),
                    saved.getCustomerName(),
                    saved.getContactLastName(),
                    saved.getContactFirstName(),
                    saved.getAddressLine1(),
                    saved.getAddressLine2(),
                    saved.getCity(),
                    saved.getState(),
                    saved.getPostalCode(),
                    saved.getCountry(),
                    saved.getPhone(),
                    saved.getCreditLimit()
            );
        } catch (Exception e) {
            throw new BadRequestException("Unable to save customer: " + e.getMessage());
        }
    }

    @Override
    public Page<OrderDto> getOrdersByCustomer(final Integer customerId, final int page, final int size) {
        if (page < 0 || size <= 0) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        final Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer with id " + customerId + " not found"));
        final Pageable pageable = PageRequest.of(page, size);
        final Page<Order> orderPage = orderRepo.findByCustomer(customer, pageable);
        return orderPage.map(CustomerServiceImpl::toOrderDto);
    }

    @Override
    public List<OrderDto> getOrdersByCustomerIdAndStatus(final Integer customerId, final String status) {
        customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer with id " + customerId + " not found"));
        final List<Order> orders = orderRepo.findByCustomerCustomerNumberAndStatus(customerId, status);
        final List<OrderDto> orderDto = new ArrayList<>();
        orders.forEach(o -> orderDto.add(toOrderDto(o)));
        return orderDto;
    }

    @Override
    public SupportDto getCustomerSupport(final Integer customerId) {
        final Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer with id " + customerId + " not found"));
        final Employee emp = customer.getSalesRep();
        if (emp == null) {
            throw new BusinessException("No support assigned to this customer");
        }
        return toSupportDto(emp);
    }

    private static CustomerDto toCustomerDto(final Customer customer) {
        return new CustomerDto(
                customer.getCustomerNumber(),
                customer.getCustomerName(),
                customer.getContactLastName(),
                customer.getContactFirstName(),
                customer.getAddressLine1(),
                customer.getAddressLine2(),
                customer.getCity(),
                customer.getState(),
                customer.getPostalCode(),
                customer.getCountry(),
                customer.getPhone(),
                customer.getCreditLimit()
        );
    }

    private static OrderDto toOrderDto(final Order order) {
        return new OrderDto(
                order.getOrderNumber(),
                order.getOrderDate(),
                order.getRequiredDate(),
                order.getShippedDate(),
                order.getStatus(),
                order.getCustomer().getCustomerName()
        );
    }

    private static SupportDto toSupportDto(final Employee employee) {
        return new SupportDto(
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getJobTitle()
        );
    }
}