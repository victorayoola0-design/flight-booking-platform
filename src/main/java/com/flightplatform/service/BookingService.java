package com.flightplatform.service;

import com.flightplatform.dto.BookingRequest;
import com.flightplatform.dto.BookingResponse;
import com.flightplatform.model.Booking;
import com.flightplatform.model.Flight;
import com.flightplatform.repository.BookingRepository;
import com.flightplatform.repository.FlightRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;

    public BookingService(BookingRepository bookingRepository, FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request){
        Flight flight = flightRepository.findById(request.getFlightId()).orElseThrow(()
                -> new RuntimeException("Flight not found with ID: " + request.getFlightId()));

        if (flight.getSeatsAvailable() <= 0){
            throw new RuntimeException("No seats available on this flight");
        }

        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setPassengerFirstName(request.getPassengerFirstName());
        booking.setPassengerLastName(request.getLastName());
        booking.setEmail(request.getEmail());
        booking.setPassengerPhone(request.getPassengerPhone());
        booking.setPassportNumber(request.getPassPortNumber());
        booking.setTotalPrice(flight.getPrice());
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        booking.setBookedAt(LocalDateTime.now());

        booking.setBookingReference(UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        flight.setSeatsAvailable(flight.getSeatsAvailable() - 1);
        flightRepository.save(flight);

        Booking saved = bookingRepository.save(booking);
        return convertToResponse(saved);
    }

    public BookingResponse getBooking(String bookingId){
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()
                -> new RuntimeException("Booking not found with ID " + bookingId));
        return convertToResponse(booking);
    }

    public List<BookingResponse> getBookingsByEmail(String email){
        return bookingRepository.findByEmail(email).stream().map(this::convertToResponse).toList();
    }

    @Transactional
    public BookingResponse cancelBooking(String bookingId){
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()
                -> new RuntimeException("Booking not found with ID: " + bookingId));

        if (booking.getStatus() == Booking.BookingStatus.CANCELLED){
            throw new RuntimeException("Booking is already cancelled");
        }
        Flight flight = booking.getFlight();
        flight.setSeatsAvailable(flight.getSeatsAvailable() + 1);
        flightRepository.save(flight);

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        Booking saved = bookingRepository.save(booking);

        return convertToResponse(saved);
    }

    private BookingResponse convertToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();

        if (booking.getId() != null) {
            response.setBookingId(booking.getId());
        }
        response.setBookingReference(booking.getBookingReference());
        response.setStatus(booking.getStatus());
        response.setPassengerFirstname(booking.getPassengerFirstName());
        response.setPassengerLastname(booking.getPassengerLastName());
        response.setPassengerEmail(booking.getEmail());
        response.setTotalPrice(booking.getTotalPrice());
        response.setBookedAt(booking.getBookedAt());

        if (booking.getFlight() != null) {
            response.setFlightNumber(booking.getFlight().getFlightNumber());
            response.setAirline(booking.getFlight().getAirline());
            response.setOrigin(booking.getFlight().getOrigin());
            response.setDestination(booking.getFlight().getDestination());
            response.setDepartureTime(booking.getFlight().getDepartureTime());
            response.setArrivalTime(booking.getFlight().getArrivalTime());
        }
        return response;
    }
}