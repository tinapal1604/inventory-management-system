package com.inventory.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="product")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true, length =50)
	private String sku;
	
	@Column(nullable = false, length=150)
	private String name;
	
	@Column(length=500)
	private String description;
	
	@Column(nullable = false)
	private Long stock = 0L;
	

	public Product() {
		super();
	}
	public Product(Long id, String sku, String name, String description) {
		super();
		this.id = id;
		this.sku = sku;
		this.name = name;
		this.description = description;
	}
	
	public Long getStock() {
		return stock;
	}
	public void setStock(Long stock) {
		this.stock = stock;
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}	

	
}
