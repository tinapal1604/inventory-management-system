package com.inventory.controller;

import com.inventory.dto.ProductResponse;
import com.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return inventoryService.getAllProducts();
    }

    @GetMapping("/{sku}")
    public ProductResponse getProductBySku(@PathVariable String sku) {
        return inventoryService.getProductBySku(sku);
    }
}