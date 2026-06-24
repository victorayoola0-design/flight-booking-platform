package com.flightplatform.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.flightplatform.model.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, String> {
	List<Flight> findByOriginAndDestination(String origin, String destination);
}
	

