package com.btvn.bai3.dto;

import lombok.Data;

@Data
public class InventoryRequest {
    private String sku;
    private Long quantity;
    private Long keeperId;
}