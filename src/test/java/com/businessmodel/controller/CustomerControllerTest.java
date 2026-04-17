package com.businessmodel.controller;

import com.businessmodel.dto.AmountDto;
import com.businessmodel.dto.CustomerDto;
import com.businessmodel.dto.OrderDto;
import com.businessmodel.dto.SupportDto;
import com.businessmodel.service.CustomerService;
import com.businessmodel.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {

    @Mock
    private CustomerService customerService;

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private CustomerController customerController;

    @Test
    void shouldReturnCustomerPageByCountry() {
        when(customerService.getCustomersByCountry(anyString(), anyInt(), anyInt()))
                .thenReturn(new PageImpl<>(List.of(new CustomerDto())));

        Page<CustomerDto> result = customerController.getCustomersByCountry("India", 0, 10);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void shouldCreateCustomer() {
        CustomerDto customerDto = new CustomerDto();
        customerDto.setCustomerNumber(1);
        customerDto.setCustomerName("Test");
        customerDto.setCountry("India");
        customerDto.setPhone("1234567890");

        when(customerService.createCustomer(customerDto)).thenReturn(customerDto);

        ResponseEntity<CustomerDto> response = customerController.createCustomer(customerDto);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(customerDto, response.getBody());
    }

    @Test
    void shouldReturnOrdersByCustomer() {
        when(customerService.getOrdersByCustomer(anyInt(), anyInt(), anyInt()))
                .thenReturn(new PageImpl<>(List.of(new OrderDto())));

        Page<OrderDto> result = customerController.getOrdersByCustomer(1, 0, 10);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void shouldReturnOrdersByCustomerAndStatus() {
        when(customerService.getOrdersByCustomerIdAndStatus(anyInt(), anyString()))
                .thenReturn(List.of(new OrderDto()));

        ResponseEntity<List<OrderDto>> response = customerController.getOrdersByCustomerIdAndStatus(1, "Shipped");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void shouldReturnCustomerSupport() {
        SupportDto supportDto = new SupportDto();
        when(customerService.getCustomerSupport(anyInt())).thenReturn(supportDto);

        ResponseEntity<SupportDto> response = customerController.getCustomerSupport(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(supportDto, response.getBody());
    }

    @Test
    void shouldReturnCustomerSpending() {
        AmountDto amountDto = new AmountDto();
        when(paymentService.getTotalPaymentAmount(anyInt())).thenReturn(amountDto);

        ResponseEntity<AmountDto> response = customerController.getCustomerSpending(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertSame(amountDto, response.getBody());
    }
}
