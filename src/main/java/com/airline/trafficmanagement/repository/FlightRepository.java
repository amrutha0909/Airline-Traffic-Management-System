package com.airline.trafficmanagement.repository;

import com.airline.trafficmanagement.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    // Find flights by airline
    List<Flight> findByAirline(String airline);
    
    // Find flights by status
    List<Flight> findByStatus(String status);
    
    // Find flights by departure airport
    List<Flight> findByDepartureAirport(String departureAirport);
    
    // Find flights by arrival airport
    List<Flight> findByArrivalAirport(String arrivalAirport);
    
    // Find flights by flight number
    Flight findByFlightNumber(String flightNumber);
}

