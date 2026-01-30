package com.airline.trafficmanagement.model;

import jakarta.persistence.*;
import lombok.*;

// Marks this class as a database entity
@Entity
@Data  // Generates getters, setters, equals, hashCode, and toString automatically
@NoArgsConstructor
@AllArgsConstructor
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;  // e.g. "DEL", "BOM"
    private String name;  // e.g. "Indira Gandhi International Airport"
    private String city;  // e.g. "New Delhi"
}
