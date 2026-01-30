package com.airline.trafficmanagement.service;

import com.airline.trafficmanagement.model.Flight;
import com.airline.trafficmanagement.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RouteService {

    private final FlightRepository flightRepository;
    private final PathFindingService pathFindingService;

    public RouteService(FlightRepository flightRepository, PathFindingService pathFindingService) {
        this.flightRepository = flightRepository;
        this.pathFindingService = pathFindingService;
    }

    public Map<String, Object> findShortestPath(String source, String destination) {
        // Fetch all flights
        List<Flight> flights = flightRepository.findAll();

        // Build graph
        pathFindingService.buildGraphFromFlights(flights);

        // Run Dijkstra
        return pathFindingService.findShortestPath(source, destination);
    }
}
