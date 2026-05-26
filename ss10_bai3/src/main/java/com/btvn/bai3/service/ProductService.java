package com.btvn.bai3.service;

import com.btvn.bai3.dto.ProductRequest;
import com.btvn.bai3.entity.Product;
import com.btvn.bai3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(ProductRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

        return productRepository.save(product);
    }
}
