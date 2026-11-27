package com.inventory.controller;


import com.inventory.dto.ReservationRequest;
import com.inventory.dto.ReservationResponse;
import com.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final InventoryService inventoryService;

    public ReservationController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public ReservationResponse createReservation(
            @RequestBody ReservationRequest request) {

        return inventoryService.createReservation(request);
    }

    @DeleteMapping("/{id}")
    public void cancelReservation(@PathVariable Long id) {
        inventoryService.cancelReservation(id);
    }
}