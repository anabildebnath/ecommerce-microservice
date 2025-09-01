package com.ecommerce.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.product.dto.ProductDto;

@Service
public interface ProductService {
    public void createProduct(ProductDto productDto);

    public List<ProductDto> getAllProducts();
}
