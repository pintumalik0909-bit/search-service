package com.flybondi.search_service.impl;

import com.flybondi.search_service.client.FlightClient;
import com.flybondi.search_service.dto.FlightResponse;
import com.flybondi.search_service.service.SearchService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchServiceImpl implements SearchService {

    private final FlightClient flightClient;

    public SearchServiceImpl(FlightClient flightClient) {
        this.flightClient = flightClient;
    }

    @Override
    public List<FlightResponse> searchFlights(String source, String destination) {
        return flightClient.searchFlights(source, destination);
    }
}
