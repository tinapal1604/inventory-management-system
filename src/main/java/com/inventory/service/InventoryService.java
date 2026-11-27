package com.inventory.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.inventory.dto.*;
import com.inventory.model.*;
import com.inventory.repository.*;

@Service
public class InventoryService {

	private final ProductRepository productRepository;
	private final StockLedgerRepository stockLedgerRepository;
	private final ReservationRepository reservationRepository;

	public InventoryService(ProductRepository productRepository, StockLedgerRepository stockLedgerRepository,
			ReservationRepository reservationRepository) {
		this.productRepository = productRepository;
		this.stockLedgerRepository = stockLedgerRepository;
		this.reservationRepository = reservationRepository;
	}

	private Product getProduct(String sku) {
		return productRepository.findBySku(sku)
				.orElseThrow(() -> new IllegalArgumentException("Product not found: " + sku));
	}

	private Product lockProduct(String sku) {
		return productRepository.findBySkuForUpdate(sku)
				.orElseThrow(() -> new IllegalArgumentException("Product not found: " + sku));
	}

	public long getStock(String sku) {
		Long stock = stockLedgerRepository.getNetStockBySku(sku);
		return stock == null ? 0L : stock;
	}

	private long getReserved(String sku) {
		Long reserved = reservationRepository.getActiveReservedQuantity(sku, LocalDateTime.now());
		return reserved == null ? 0L : reserved;
	}

	private ProductResponse productResponse(Product p) {
		long stock = getStock(p.getSku());
		long reserved = getReserved(p.getSku());

		return new ProductResponse(p.getId(), p.getSku(), p.getName(), p.getDescription(), stock, reserved,
				stock - reserved);
	}

	@Transactional(readOnly = true)
	public List<ProductResponse> getAllProducts() {
		return productRepository.findAll().stream().map(product -> {
			Long stock = product.getStock() == null ? 0L : product.getStock();
			Long reserved = 0L;

			return new ProductResponse(product.getId(), product.getSku(), product.getName(), product.getDescription(),
					stock, reserved, stock - reserved);
		}).toList();
	}

	@Transactional(readOnly = true)
	public ProductResponse getProductBySku(String sku) {
		return productResponse(getProduct(sku));
	}

	@Transactional
	public ProductResponse stockIn(StockInRequest request) {
		Product product = lockProduct(request.getSku());

		boolean duplicateDelivery = stockLedgerRepository.existsByDeliveryId(request.getDeliveryId());

		if (duplicateDelivery) {
			throw new IllegalArgumentException("Delivery ID already processed: " + request.getDeliveryId());
		}

		StockLedger ledger = new StockLedger();
		ledger.setSku(product.getSku());
		ledger.setMovementType(StockLedger.MovementType.IN);
		ledger.setQuantity(request.getQuantity());
		ledger.setDeliveryId(request.getDeliveryId());
		ledger.setDirection("IN");

		stockLedgerRepository.save(ledger);

		return productResponse(product);
	}

	@Transactional
	public ProductResponse stockOut(StockOutRequest request) {
		Product product = lockProduct(request.getSku());

		long stock = getStock(request.getSku());
		long reserved = getReserved(request.getSku());
		long available = stock - reserved;

		if (request.getQuantity() > available) {
			throw new IllegalArgumentException("Insufficient available stock. Available: " + available);
		}

		StockLedger ledger = new StockLedger();
		ledger.setSku(product.getSku());
		ledger.setMovementType(StockLedger.MovementType.OUT);
		ledger.setQuantity(request.getQuantity());
		ledger.setDirection("OUT");

		stockLedgerRepository.save(ledger);

		return productResponse(product);
	}

	@Transactional
	public ReservationResponse createReservation(ReservationRequest request) {
		Product product = lockProduct(request.getSku());

		long available = getStock(request.getSku()) - getReserved(request.getSku());

		if (request.getQuantity() > available) {
			throw new IllegalArgumentException("Insufficient available stock. Available: " + available);
		}

		Reservation reservation = new Reservation();
		reservation.setSku(product.getSku());
		reservation.setQuantity(request.getQuantity());

		LocalDateTime now = LocalDateTime.now();
		reservation.setCreatedAt(now);
		reservation.setExpiresAt(now.plusMinutes(15));
		reservation.setStatus(Reservation.Status.ACTIVE);

		// Set both explicitly so the response contains the expiry.
		reservation = reservationRepository.save(reservation);

		return new ReservationResponse(reservation);
	}

	@Transactional
	public ReservationResponse cancelReservation(Long id) {
		Reservation reservation = reservationRepository.findByIdForUpdate(id)
				.orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + id));

		if (reservation.getStatus() != Reservation.Status.ACTIVE) {
			throw new IllegalArgumentException("Reservation is not active");
		}

		if (!reservation.getExpiresAt().isAfter(LocalDateTime.now())) {
			reservation.setStatus(Reservation.Status.EXPIRED);
			return new ReservationResponse(reservation);
		}

		reservation.setStatus(Reservation.Status.CANCELLED);

		return new ReservationResponse(reservation);
	}

	@Transactional(readOnly = true)
	public List<StockSummaryResponse> getStockSummary() {
		return productRepository.findAll().stream().map(p -> {
			long stock = getStock(p.getSku());
			long reserved = getReserved(p.getSku());

			return new StockSummaryResponse(p.getSku(), stock, reserved, stock - reserved);
		}).toList();
	}

	@Transactional
	public int expireReservations() {
		LocalDateTime now = LocalDateTime.now();

		List<Reservation> expired = reservationRepository
				.findByStatusAndExpiresAtLessThanEqual(Reservation.Status.ACTIVE, now);

		expired.forEach(r -> r.setStatus(Reservation.Status.EXPIRED));

		return expired.size();
	}
}
