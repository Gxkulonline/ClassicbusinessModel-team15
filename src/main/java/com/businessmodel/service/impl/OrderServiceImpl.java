package com.businessmodel.service.impl;

import com.businessmodel.dto.*;
import com.businessmodel.entity.*;
import com.businessmodel.exception.BadRequestException;
import com.businessmodel.exception.ResourceNotFoundException;
import com.businessmodel.repository.*;
import com.businessmodel.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final CustomerRepo customerRepo;

    // Constructor replacing @RequiredArgsConstructor
    @Autowired
    public OrderServiceImpl(OrderRepo orderRepo, CustomerRepo customerRepo) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
    }

    @Override
    public Page<OrderDto> getOrdersByStatus(final String status, final int page, final int size) {
        if (page < 0 || size <= 0) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        if (status == null || status.isBlank()) {
            throw new BadRequestException("Status cannot be null or empty");
        }
        final Pageable pageable = PageRequest.of(page, size);
        final Page<Order> orderPage = orderRepo.findByStatus(status, pageable);
        return orderPage.map(OrderServiceImpl::toOrderDto);
    }

    @Override
    public OrderWithDetailsDto getOrderWithDetails(final Integer orderId) {
        final Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not find with id: " + orderId));
        return toOrderWithDetailsDto(order);
    }

    @Override
    public OrderWithDetailsDto createOrder(final OrderWithDetailsDto orderWithDetailsDto) {
        if (orderWithDetailsDto == null) {
            throw new BadRequestException("Order payload must not be null");
        }
        if (orderWithDetailsDto.getOrderNumber() == null) {
            throw new BadRequestException("Order number is required");
        }
        if (orderWithDetailsDto.getCustomerName() == null || orderWithDetailsDto.getCustomerName().isBlank()) {
            throw new BadRequestException("Customer name is required");
        }

        final Customer customer = customerRepo.findByCustomerName(orderWithDetailsDto.getCustomerName())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with name: " + orderWithDetailsDto.getCustomerName()));

        final Order order = new Order();
        order.setOrderNumber(orderWithDetailsDto.getOrderNumber());
        order.setOrderDate(orderWithDetailsDto.getOrderDate());
        order.setStatus(orderWithDetailsDto.getStatus());
        order.setCustomer(customer);
        order.setOrderDetails(null);

        final Order savedOrder = orderRepo.save(order);
        return toOrderWithDetailsDto(savedOrder);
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

    private static OrderDetailDto toOrderDetailDto(final OrderDetail detail) {
        return new OrderDetailDto(
                detail.getProduct().getProductCode(),
                detail.getProduct().getProductName(),
                detail.getQuantityOrdered(),
                detail.getPriceEach()
        );
    }

    private static OrderWithDetailsDto toOrderWithDetailsDto(final Order order) {
        final List<OrderDetailDto> items = order.getOrderDetails() == null
                ? List.of()
                : order.getOrderDetails().stream()
                        .map(OrderServiceImpl::toOrderDetailDto)
                        .toList();
        return new OrderWithDetailsDto(
                order.getOrderNumber(),
                order.getOrderDate(),
                order.getStatus(),
                order.getCustomer().getCustomerName(),
                items
        );
    }
}