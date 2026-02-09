package com.flybondi.search_service.controller;

import com.flybondi.search_service.dto.FlightResponse;
import com.flybondi.search_service.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchService service;

    public SearchController(SearchService service) {
        this.service = service;
    }

    @GetMapping
    public List<FlightResponse> search(
            @RequestParam String source,
            @RequestParam String destination
    ) {
        return service.searchFlights(source, destination);
    }
}
