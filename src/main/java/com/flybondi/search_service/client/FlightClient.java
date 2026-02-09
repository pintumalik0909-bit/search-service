package com.flybondi.search_service.client;

import com.flybondi.search_service.dto.FlightResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "FLIGHT-SERVICE")
public interface FlightClient {

    @GetMapping("/flights/search")
    List<FlightResponse> searchFlights(
            @RequestParam String source,
            @RequestParam String destination
    );
}
