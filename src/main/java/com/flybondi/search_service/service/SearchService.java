package com.flybondi.search_service.service;

import com.flybondi.search_service.dto.FlightResponse;

import java.util.List;

public interface SearchService {

    List<FlightResponse> searchFlights(String source, String destination);
}
