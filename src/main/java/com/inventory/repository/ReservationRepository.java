package com.inventory.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.inventory.model.Reservation;

import jakarta.persistence.LockModeType;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

	@Query(value = """
		    SELECT COALESCE(SUM(quantity), 0)
		    FROM reservation
		    WHERE sku = :sku
		      AND status = 'ACTIVE'
		      AND expires_at > :now
		    """, nativeQuery = true)
		long getActiveReservedQuantity(
		    @Param("sku") String sku,
		    @Param("now") LocalDateTime now
		);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Reservation r WHERE r.id = :id")
    Optional<Reservation> findByIdForUpdate(@Param("id") Long id);

    List<Reservation> findByStatusAndExpiresAtLessThanEqual(
        Reservation.Status status,
        LocalDateTime time
    );
}