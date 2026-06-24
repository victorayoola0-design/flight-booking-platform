package com.flightplatform.controller;


import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.flightplatform.model.Flight;
import com.flightplatform.service.FlightSearchService;


@RestController
public class FlightController {
	private final FlightSearchService flightSearchService;
	
	public FlightController(FlightSearchService flightSearchService) {
		this.flightSearchService = flightSearchService;
		}
	@GetMapping("/flights")
	public List<Flight> searchFlights(
			@RequestParam String origin, @RequestParam String Destination){
		return flightSearchService.searchFlights(origin, Destination);
 	}
}
