package com.businessmodel.controller;

import com.businessmodel.dto.AmountDto;
import com.businessmodel.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentControllerTest {

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private PaymentController paymentController;

    @Test
    void shouldReturnYearlyRevenue() {
        AmountDto dto = new AmountDto();
        when(paymentService.getYearlyRevenue()).thenReturn(java.util.List.of(dto));

        ResponseEntity<java.util.List<AmountDto>> response = paymentController.getYearlyRevenue();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void shouldCreatePayment() {
        AmountDto request = new AmountDto();
        request.setCustomerNumber(1);
        request.setCheckNumber("CHK-100");
        request.setPaymentDate(LocalDate.now());
        request.setAmount(new BigDecimal("100.00"));

        when(paymentService.createPayment(request)).thenReturn(request);

        ResponseEntity<AmountDto> response = paymentController.createPayment(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(request, response.getBody());
    }
}
