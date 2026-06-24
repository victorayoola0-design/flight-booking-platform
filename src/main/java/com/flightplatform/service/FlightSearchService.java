package com.flightplatform.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.flightplatform.model.AviationStackResponse;
import com.flightplatform.model.Flight;
import com.flightplatform.model.AviationStackResponse.FlightData;
import com.flightplatform.repository.FlightRepository;


@Service
public class FlightSearchService {
	private final RestClient restClient;
	private final FlightRepository flightRepository;
	
	@Value("${aviationstack.api.key}")
	private String apiKey;
	
	private static final String BASE_URL = "https://api.aviationstack.com/v1";
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
	
	public FlightSearchService(FlightRepository flightRepository) {
		this.flightRepository = flightRepository;
		this.restClient = RestClient.create();
	}
	public List<Flight> searchFlights(String origin, String destination){
		try {
			AviationStackResponse response = restClient.get().uri(BASE_URL + "/flights?access_key={key}&dep_iata={origin}&arr_iata={dest}", apiKey, origin, destination)
					.retrieve().body(AviationStackResponse.class);
			
			if (response == null || response.getData() == null) {
			return Collections.emptyList();	
		}
		List<Flight> flights = response.getData().stream().map(this::convertToFlight).toList();
		flightRepository.saveAll(flights);
		return flights;
		}catch (Exception e) {
			System.err.println("AviationStack API error: " + e.getMessage());
			return flightRepository.findByOriginAndDestination(origin, destination);
		}
	}
	private Flight convertToFlight(FlightData data) {
		Flight flight = new Flight();
		
		flight.setAirline(data.getAirline() != null ? data.getAirline().getName() : "Unknown");
		flight.setDestination(data.getArrival() != null ? data.getArrival().getIata() : "");
		flight.setArrivalTime(parseDateTime(data.getArrival() != null ? data.getArrival().getScheduled() : null));
		flight.setPrice(new BigDecimal("450.00"));
		flight.setSeatsAvailable(20);
		return flight;
		}
	private LocalDateTime parseDateTime(String dateTimeStr) {
		if (dateTimeStr == null || dateTimeStr.isEmpty()){
			return LocalDateTime.now();
		}
		try {
			return LocalDateTime.parse(dateTimeStr.substring(0, 19), FORMATTER);
		} catch (Exception e) {
			return LocalDateTime.now();	
			}
	}
}