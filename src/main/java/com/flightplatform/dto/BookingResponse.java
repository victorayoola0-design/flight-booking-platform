package com.flightplatform.dto;

import com.flightplatform.model.Booking;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private String bookingId;
    private String bookingReference;
    private Booking.BookingStatus status;
    private String flightNumber;
    private String airline;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String passengerFirstname;
    private String passengerLastname;
    private String passengerEmail;
    private BigDecimal totalPrice;
    private LocalDateTime bookedAt;
}
