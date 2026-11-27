package com.inventory.controller;

import com.inventory.dto.StockInRequest;
import com.inventory.dto.StockOutRequest;
import com.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
public class StockController {

    private final InventoryService inventoryService;

    public StockController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/stock-in")
    public void stockIn(@RequestBody StockInRequest request) {
        inventoryService.stockIn(request);
    }

    @PostMapping("/stock-out")
    public void stockOut(@RequestBody StockOutRequest request) {
        inventoryService.stockOut(request);
    }

    @GetMapping("/stock")
    public Long getStockSummary(@RequestParam String sku) {
        return inventoryService.getStock(sku);
    }
}
