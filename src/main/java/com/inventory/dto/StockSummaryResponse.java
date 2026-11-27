package com.inventory.dto;


public class StockSummaryResponse {

    private String sku;
    private Long stock;
    private Long reserved;
    private Long available;

    public StockSummaryResponse() {
    }

    public StockSummaryResponse(
            String sku, Long stock, Long reserved, Long available) {
        this.sku = sku;
        this.stock = stock;
        this.reserved = reserved;
        this.available = available;
    }

    public String getSku() { return sku; }
    public Long getStock() { return stock; }
    public Long getReserved() { return reserved; }
    public Long getAvailable() { return available; }
}
