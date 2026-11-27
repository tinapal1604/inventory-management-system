package com.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class StockInRequest {

	 	@NotBlank
	    private String sku;

	    @NotNull
	    @Positive
	    private Integer quantity;

	    @NotBlank
	    private String deliveryId;

	    public String getSku() {
	        return sku;
	    }

	    public void setSku(String sku) {
	        this.sku = sku;
	    }

	    public Integer getQuantity() {
	        return quantity;
	    }

	    public void setQuantity(Integer quantity) {
	        this.quantity = quantity;
	    }

	    public String getDeliveryId() {
	        return deliveryId;
	    }

	    public void setDeliveryId(String deliveryId) {
	        this.deliveryId = deliveryId;
	    }
}
