package com.airline.trafficmanagement.algorithm;

/**
 * Represents a directed connection (edge) between two airports.
 * Each edge has a destination (airport code) and a cost (like distance, time, etc.)
 */
public class Edge {
    private String destination;  // The airport code we're going to
    private double cost;         // Distance or weight

    public Edge(String destination, double cost) {
        this.destination = destination;
        this.cost = cost;
    }

    public String getDestination() {
        return destination;
    }

    public double getCost() {
        return cost;
    }
}
