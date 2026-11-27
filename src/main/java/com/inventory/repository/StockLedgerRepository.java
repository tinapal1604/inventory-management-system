package com.inventory.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.inventory.model.StockLedger;

public interface StockLedgerRepository
        extends JpaRepository<StockLedger, Long> {

    List<StockLedger> findBySkuOrderByCreatedAtDesc(String sku);

    List<StockLedger> findBySku(String sku);

    boolean existsByDeliveryId(String deliveryId);

    @Query(value = """
        SELECT COALESCE(SUM(
            CASE
                WHEN movement_type = 'IN' THEN quantity
                WHEN movement_type = 'OUT' THEN -quantity
                ELSE 0
            END
        ), 0)
        FROM stock_ledger
        WHERE sku = :sku
        """, nativeQuery = true)
    long getNetStockBySku(@Param("sku") String sku);
}