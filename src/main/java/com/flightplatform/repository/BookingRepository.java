package com.flightplatform.repository;

import com.flightplatform.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, String> {
    List<Booking> findByEmail(String email);
    Optional<Booking> findByBookingReference(String email);
    List<Booking> findByFlightId(String flightId);
}
