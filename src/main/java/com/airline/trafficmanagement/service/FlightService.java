package com.airline.trafficmanagement.service;

import com.airline.trafficmanagement.dto.FlightRequest;
import com.airline.trafficmanagement.model.Flight;
import com.airline.trafficmanagement.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightService {
    
    @Autowired
    private FlightRepository flightRepository;
    
    // Get all flights
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }
    
    // Get flight by ID
    public Optional<Flight> getFlightById(Long id) {
        return flightRepository.findById(id);
    }
    
    // Add a new flight
    public Flight addFlight(FlightRequest flightRequest) {
        Flight flight = new Flight();
        flight.setFlightNumber(flightRequest.getFlightNumber());
        flight.setAirline(flightRequest.getAirline());
        flight.setDepartureAirport(flightRequest.getDepartureAirport());
        flight.setArrivalAirport(flightRequest.getArrivalAirport());
        flight.setDepartureTime(flightRequest.getDepartureTime());
        flight.setArrivalTime(flightRequest.getArrivalTime());
        flight.setStatus(flightRequest.getStatus());
        flight.setGateNumber(flightRequest.getGateNumber());
        flight.setTerminal(flightRequest.getTerminal());
        
        return flightRepository.save(flight);
    }
    
    // Update flight
    public Flight updateFlight(Long id, FlightRequest flightRequest) {
        Optional<Flight> existingFlight = flightRepository.findById(id);
        if (existingFlight.isPresent()) {
            Flight flight = existingFlight.get();
            flight.setFlightNumber(flightRequest.getFlightNumber());
            flight.setAirline(flightRequest.getAirline());
            flight.setDepartureAirport(flightRequest.getDepartureAirport());
            flight.setArrivalAirport(flightRequest.getArrivalAirport());
            flight.setDepartureTime(flightRequest.getDepartureTime());
            flight.setArrivalTime(flightRequest.getArrivalTime());
            flight.setStatus(flightRequest.getStatus());
            flight.setGateNumber(flightRequest.getGateNumber());
            flight.setTerminal(flightRequest.getTerminal());
            
            return flightRepository.save(flight);
        }
        return null;
    }
    
    // Delete flight
    public boolean deleteFlight(Long id) {
        if (flightRepository.existsById(id)) {
            flightRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Find flights by airline
    public List<Flight> getFlightsByAirline(String airline) {
        return flightRepository.findByAirline(airline);
    }
    
    // Find flights by status
    public List<Flight> getFlightsByStatus(String status) {
        return flightRepository.findByStatus(status);
    }
    
    // Find flights by departure airport
    public List<Flight> getFlightsByDepartureAirport(String departureAirport) {
        return flightRepository.findByDepartureAirport(departureAirport);
    }
    
    // Find flights by arrival airport
    public List<Flight> getFlightsByArrivalAirport(String arrivalAirport) {
        return flightRepository.findByArrivalAirport(arrivalAirport);
    }
    
    // Find flight by flight number
    public Flight getFlightByFlightNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber);
    }
}

