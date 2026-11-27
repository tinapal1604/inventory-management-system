package com.inventory.dto;

public class ProductResponse {

    private Long id;
    private String sku;
    private String name;
    private String description;
    private Long stock;
    private Long reserved;
    private Long available;

    public ProductResponse() {
    }

    public ProductResponse(
            Long id, String sku, String name, String description,
            Long stock, Long reserved, Long available) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.reserved = reserved;
        this.available = available;
    }

    public ProductResponse(Long id, String sku, String name, String description) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.description = description;
    }
    
    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Long getStock() { return stock; }
    public Long getReserved() { return reserved; }
    public Long getAvailable() { return available; }
}
