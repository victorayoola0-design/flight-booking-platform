package com.flightplatform.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bookings")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;
	
	@ManyToOne
	@JoinColumn(name = "flight_id", nullable = false)
	private Flight flight;
	
	@Column(nullable = false)
	private String passengerFirstName;
	
	@Column(nullable = false)
	private String email;
	
	@Column(nullable = false)
	private String passengerLastName;
	
	@Column(nullable = false)
	private String passengerPhone;
	
	@Column(nullable = false)
	private String passportNumber;
	
	@Column(nullable = false)
	private BigDecimal totalPrice;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private BookingStatus status;
	
	@Column(nullable = false)
	private LocalDateTime bookedAt;

	@Column(nullable = false)
	private String bookingReference;

	public enum BookingStatus{
		PENDING,CONFIRMED,CANCELLED,REFUNDED;
	}
}
