package com.flightplatform.model;


import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AviationStackResponse {
	
	@JsonProperty
	private List<FlightData> data;
	
	@Data
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class FlightData{
		
		@JsonProperty("flight_date")
		private String flightDate;
		
		@JsonProperty("flight_status")
		private String flightStatus;
		
		@JsonProperty("departure")
		private Airport departure;
		
		@JsonProperty("arrival")
		private Airport arrival;
		
		@JsonProperty("airline")
		private Airline airline;
		
		@JsonProperty("flight")
		private FlightInfo flight;
	}
	
	@Data
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Airport{
		
		@JsonProperty("airport")
		private String airport;
		
		@JsonProperty("iata")
		private String iata;
		
		@JsonProperty("scheduled")
		private String scheduled;
		
		@JsonProperty("estimated")
		private String estimated;
		
		@JsonProperty("delay")
		private Integer delay;
	}
	
	@Data
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class Airline{
		
		@JsonProperty("name")
		private String name;
		
		@JsonProperty("iata")
		private String iata;
	}
	
	@Data
	@JsonIgnoreProperties(ignoreUnknown = true)
	public static class FlightInfo{
		
		@JsonProperty("number")
		private String number;
		
		@JsonProperty("iata")
		private String iata;
	}
}
