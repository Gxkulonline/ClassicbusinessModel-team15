package com.businessmodel.service.impl;

import com.businessmodel.dto.ProductDto;
import com.businessmodel.entity.Product;
import com.businessmodel.entity.ProductLine;
import com.businessmodel.exception.BadRequestException;
import com.businessmodel.repository.ProductLineRepo;
import com.businessmodel.repository.ProductRepo;
import com.businessmodel.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ProductLineRepo productLineRepo;

    @Override
    public Page<ProductDto> findProductsByProductLine(final String productLine, final int page, final int size) {
        if (page < 0 || size <= 0) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        if (productLine == null || productLine.isBlank()) {
            throw new BadRequestException("ProductLine is required");
        }
        final ProductLine line = productLineRepo.findById(productLine)
                .orElseThrow(() -> new BadRequestException("ProductLine not found: " + productLine));
        final Pageable pageable = PageRequest.of(page, size);
        final Page<Product> productPage = productRepo.findProductByProductLine(line, pageable);
        return productPage.map(product -> new ProductDto(
                product.getProductCode(),
                product.getProductName(),
                product.getProductLine(),
                product.getProductScale(),
                product.getProductVendor(),
                product.getQuantityInStock(),
                product.getBuyPrice(),
                product.getMsrp(),
                product.getProductDesc()
        ));
    }
    @Override
    public ProductDto createProduct(final ProductDto productDto) {
        if (productDto == null) {
            throw new BadRequestException("Product payload is required");
        }
        if (productDto.getProductCode() == null || productDto.getProductCode().isBlank()) {
            throw new BadRequestException("Product code is required");
        }
        if (productDto.getProductLine() == null || productDto.getProductLine().getProductLine() == null || productDto.getProductLine().getProductLine().isBlank()) {
            throw new BadRequestException("Product line is required");
        }

        final ProductLine line = productLineRepo.findById(productDto.getProductLine().getProductLine())
                .orElseThrow(() -> new BadRequestException("ProductLine not found: " + productDto.getProductLine().getProductLine()));

        final Product product = new Product();
        product.setProductCode(productDto.getProductCode());
        product.setProductName(productDto.getProductName());
        product.setProductLine(line);
        product.setProductScale(productDto.getProductScale());
        product.setProductVendor(productDto.getProductVendor());
        product.setQuantityInStock(productDto.getQuantityInStock());
        product.setBuyPrice(productDto.getBuyPrice());
        product.setMsrp(productDto.getMsrp());
        product.setProductDesc(productDto.getProductDesc());
        final Product saved = productRepo.save(product);
        return new ProductDto(
                saved.getProductCode(),
                saved.getProductName(),
                saved.getProductLine(),
                saved.getProductScale(),
                saved.getProductVendor(),
                saved.getQuantityInStock(),
                saved.getBuyPrice(),
                saved.getMsrp(),
                saved.getProductDesc()
        );
    }
}