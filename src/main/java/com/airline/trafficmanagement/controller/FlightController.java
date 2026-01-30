package com.airline.trafficmanagement.controller;

import com.airline.trafficmanagement.dto.FlightRequest;
import com.airline.trafficmanagement.model.Flight;
import com.airline.trafficmanagement.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping("/health")
    public String health() {
        return "Airline Traffic Management System is running!";
    }

    // Get all flights
    @GetMapping("/flights")
    public ResponseEntity<List<Flight>> getAllFlights() {
        List<Flight> flights = flightService.getAllFlights();
        return ResponseEntity.ok(flights);
    }

    // Get flight by ID
    @GetMapping("/flights/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        Optional<Flight> flight = flightService.getFlightById(id);
        if (flight.isPresent()) {
            return ResponseEntity.ok(flight.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Add a new flight
    @PostMapping("/flights")
    public ResponseEntity<Flight> addFlight(@RequestBody FlightRequest flightRequest) {
        try {
            Flight newFlight = flightService.addFlight(flightRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(newFlight);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Update flight
    @PutMapping("/flights/{id}")
    public ResponseEntity<Flight> updateFlight(@PathVariable Long id, @RequestBody FlightRequest flightRequest) {
        Flight updatedFlight = flightService.updateFlight(id, flightRequest);
        if (updatedFlight != null) {
            return ResponseEntity.ok(updatedFlight);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete flight
    @DeleteMapping("/flights/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable Long id) {
        boolean deleted = flightService.deleteFlight(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Find flights by airline
    @GetMapping("/flights/airline/{airline}")
    public ResponseEntity<List<Flight>> getFlightsByAirline(@PathVariable String airline) {
        List<Flight> flights = flightService.getFlightsByAirline(airline);
        return ResponseEntity.ok(flights);
    }

    // Find flights by status
    @GetMapping("/flights/status/{status}")
    public ResponseEntity<List<Flight>> getFlightsByStatus(@PathVariable String status) {
        List<Flight> flights = flightService.getFlightsByStatus(status);
        return ResponseEntity.ok(flights);
    }

    // Find flights by departure airport
    @GetMapping("/flights/departure/{departureAirport}")
    public ResponseEntity<List<Flight>> getFlightsByDepartureAirport(@PathVariable String departureAirport) {
        List<Flight> flights = flightService.getFlightsByDepartureAirport(departureAirport);
        return ResponseEntity.ok(flights);
    }

    // Find flights by arrival airport
    @GetMapping("/flights/arrival/{arrivalAirport}")
    public ResponseEntity<List<Flight>> getFlightsByArrivalAirport(@PathVariable String arrivalAirport) {
        List<Flight> flights = flightService.getFlightsByArrivalAirport(arrivalAirport);
        return ResponseEntity.ok(flights);
    }

    // Find flight by flight number
    @GetMapping("/flights/number/{flightNumber}")
    public ResponseEntity<Flight> getFlightByFlightNumber(@PathVariable String flightNumber) {
        Flight flight = flightService.getFlightByFlightNumber(flightNumber);
        if (flight != null) {
            return ResponseEntity.ok(flight);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
