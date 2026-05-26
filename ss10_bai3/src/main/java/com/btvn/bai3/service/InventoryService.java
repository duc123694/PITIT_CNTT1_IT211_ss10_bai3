package com.btvn.bai3.service;

import com.btvn.bai3.dto.InventoryRequest;
import com.btvn.bai3.entity.Product;
import com.btvn.bai3.repository.ProductRepository;
import com.btvn.bai3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public void importProduct(InventoryRequest request) {

        keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy nhân viên kho"));

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy SKU"));

        productRepository.importProduct(
                request.getSku(),
                request.getQuantity()
        );
    }

    @Transactional
    public void exportProduct(InventoryRequest request) {

        keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy nhân viên kho"));

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() ->
                        new IllegalArgumentException("Không tìm thấy SKU"));

        if (product.getQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException(
                    "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
            );
        }

        productRepository.exportProduct(
                request.getSku(),
                request.getQuantity()
        );
    }

    public List<Product> lowStock() {
        return productRepository.findByQuantityLessThan(5L);
    }
}
