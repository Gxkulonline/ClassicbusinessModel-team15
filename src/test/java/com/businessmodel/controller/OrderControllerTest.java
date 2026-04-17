package com.businessmodel.controller;

import com.businessmodel.dto.OrderDto;
import com.businessmodel.dto.OrderWithDetailsDto;
import com.businessmodel.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @Test
    void shouldReturnOrderWithDetails() {
        OrderWithDetailsDto dto = new OrderWithDetailsDto();
        when(orderService.getOrderWithDetails(anyInt())).thenReturn(dto);

        OrderWithDetailsDto result = orderController.getOrderWithDetails(1);

        assertSame(dto, result);
    }

    @Test
    void shouldReturnOrdersByStatus() {
        when(orderService.getOrdersByStatus(anyString(), anyInt(), anyInt()))
                .thenReturn(new PageImpl<>(List.of(new OrderDto())));

        Page<OrderDto> result = orderController.getOrdersByStatus("Shipped", 0, 10);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void shouldCreateOrder() {
        OrderWithDetailsDto request = new OrderWithDetailsDto();
        when(orderService.createOrder(request)).thenReturn(request);

        ResponseEntity<OrderWithDetailsDto> response = orderController.createOrder(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(request, response.getBody());
    }
}
