package com.businessmodel.controller;

import com.businessmodel.dto.ProductDto;
import com.businessmodel.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    @Test
    void shouldReturnProductsByProductLine() {
        when(productService.findProductsByProductLine(anyString(), anyInt(), anyInt()))
                .thenReturn(new PageImpl<>(List.of(new ProductDto())));

        Page<ProductDto> result = productController.findProductsByProductLine("Classic Cars", 0, 10);

        assertNotNull(result);
        assertEquals(1, result.getTotalElements());
    }

    @Test
    void shouldCreateProduct() {
        ProductDto request = new ProductDto();
        request.setProductCode("P1001");
        request.setProductName("Test Product");
        request.setProductLine(null);
        request.setQuantityInStock((short) 1);
        request.setBuyPrice(new BigDecimal("10.00"));
        request.setMsrp(new BigDecimal("20.00"));

        when(productService.createProduct(request)).thenReturn(request);

        ResponseEntity<ProductDto> response = productController.createProduct(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(request, response.getBody());
    }
}
