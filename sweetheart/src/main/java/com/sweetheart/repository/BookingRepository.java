package com.sweetheart.repository;

import com.sweetheart.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByPin(String pin);

    boolean existsByPin(String pin);

    // Returns all bookings sorted by requiredDate ASC (most urgent first)
    List<Booking> findAllByOrderByRequiredDateAsc();

    // Bookings on a specific date
    List<Booking> findByRequiredDate(LocalDate date);

    // Bookings between two dates
    @Query("SELECT b FROM Booking b WHERE b.requiredDate BETWEEN :from AND :to ORDER BY b.requiredDate ASC")
    List<Booking> findByDateRange(LocalDate from, LocalDate to);
}