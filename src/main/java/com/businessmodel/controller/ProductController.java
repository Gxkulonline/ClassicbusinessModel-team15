package com.businessmodel.controller;

import com.businessmodel.dto.ProductDto;
import com.businessmodel.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Constructor replacing @RequiredArgsConstructor
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<ProductDto> findProductsByProductLine(@RequestParam final String productLine,
                                                      @RequestParam(defaultValue = "0") final int page,
                                                      @RequestParam(defaultValue = "10") final int size) {
        return productService.findProductsByProductLine(productLine, page, size);
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody final ProductDto productDto) {
        final ProductDto created = productService.createProduct(productDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
}