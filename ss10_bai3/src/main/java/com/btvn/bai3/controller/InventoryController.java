package com.btvn.bai3.controller;

import com.btvn.bai3.dto.InventoryRequest;
import com.btvn.bai3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public ResponseEntity<String> importProduct(
            @RequestBody InventoryRequest request
    ) {

        inventoryService.importProduct(request);

        return ResponseEntity.ok("Import thành công");
    }

    @PostMapping("/export")
    public ResponseEntity<String> exportProduct(
            @RequestBody InventoryRequest request
    ) {

        inventoryService.exportProduct(request);

        return ResponseEntity.ok("Export thành công");
    }

    @GetMapping("/low-stock")
    public ResponseEntity<?> lowStock() {
        return ResponseEntity.ok(
                inventoryService.lowStock()
        );
    }
}
