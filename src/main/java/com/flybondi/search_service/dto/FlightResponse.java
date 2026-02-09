package com.flybondi.search_service.dto;

import lombok.Data;

@Data
public class FlightResponse {

    private Long id;
    private String flightNumber;
    private String airline;
    private String source;
    private String destination;
    private String departureDate;
    private double price;
    private int availableSeats;
}
