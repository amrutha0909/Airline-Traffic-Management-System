package com.airline.trafficmanagement.repository;

import com.airline.trafficmanagement.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {
    Airport findByCode(String code);  // Find airport by code like "DEL"
}
