package com.businessmodel.controller;

import com.businessmodel.dto.OrderDto;
import com.businessmodel.dto.OrderWithDetailsDto;
import com.businessmodel.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    // Constructor replacing @RequiredArgsConstructor
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public OrderWithDetailsDto getOrderWithDetails(@PathVariable final Integer id) {
        return orderService.getOrderWithDetails(id);
    }

    @GetMapping
    public Page<OrderDto> getOrdersByStatus(@RequestParam final String status,
                                            @RequestParam(defaultValue = "0") final int page,
                                            @RequestParam(defaultValue = "10") final int size) {
        return orderService.getOrdersByStatus(status, page, size);
    }

    @PostMapping
    public ResponseEntity<OrderWithDetailsDto> createOrder(@RequestBody final OrderWithDetailsDto orderWithDetailsDto) {
        final OrderWithDetailsDto createdOrder = orderService.createOrder(orderWithDetailsDto);
        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }
}