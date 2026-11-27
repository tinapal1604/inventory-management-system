package com.inventory.dto;


import java.time.LocalDateTime;

import com.inventory.model.Reservation;

public class ReservationResponse {

    private Long id;
    private String sku;
    private Integer quantity;
    private Reservation.Status status;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

    public ReservationResponse() {
    }

    public ReservationResponse(Reservation reservation) {
        this.id = reservation.getId();
        this.sku = reservation.getSku();
        this.quantity = reservation.getQuantity();
        this.status = reservation.getStatus();
        this.createdAt = reservation.getCreatedAt();
        this.expiresAt = reservation.getExpiresAt();
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public Integer getQuantity() { return quantity; }
    public Reservation.Status getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
}
