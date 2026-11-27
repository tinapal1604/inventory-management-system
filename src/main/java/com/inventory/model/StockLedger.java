package com.inventory.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "stock_ledger")
@Data
public class StockLedger {
	 public enum MovementType {
	        IN, OUT
	    }

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "sku", nullable = false)
	    private String sku;

	    @Enumerated(EnumType.STRING)
	    @Column(name = "movement_type", nullable = false, length = 10)
	    private MovementType movementType;

	    @Column(nullable = false)
	    private Integer quantity;

	    @Column(name = "delivery_id", length = 100)
	    private String deliveryId;

	    @Column(name = "created_at", nullable = false)
	    private LocalDateTime createdAt;
	    
	    @Column(name = "direction", nullable = false)
	    private String direction;


		public StockLedger() {
	    }

	    @PrePersist
	    public void prePersist() {
	        if (createdAt == null) {
	            createdAt = LocalDateTime.now();
	        }
	    }
	    public String getDirection() {
			return direction;
		}

		public void setDirection(String direction) {
			this.direction = direction;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getSku() {
			return sku;
		}

		public void setSku(String sku) {
			this.sku = sku;
		}

		public MovementType getMovementType() {
			return movementType;
		}

		public void setMovementType(MovementType movementType) {
			this.movementType = movementType;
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

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
}
