package com.airline.trafficmanagement.service;

import com.airline.trafficmanagement.model.Flight;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class PathFindingService {

    private final Map<String, List<Edge>> graph = new HashMap<>();

    static class Edge {
        String destination;
        double distance;

        Edge(String destination, double distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    // Build graph from flights
    public void buildGraphFromFlights(List<Flight> flights) {
    graph.clear();
    for (Flight flight : flights) {
        String source = flight.getDepartureAirport().toUpperCase();
        String destination = flight.getArrivalAirport().toUpperCase();
        double distance = flight.getDistance();

        graph.putIfAbsent(source, new ArrayList<>());
        graph.get(source).add(new Edge(destination, distance));

        // Optional: make routes bidirectional
        graph.putIfAbsent(destination, new ArrayList<>());
        graph.get(destination).add(new Edge(source, distance));
    }
}


    // Run Dijkstra
    public Map<String, Object> findShortestPath(String source, String destination) {
        Map<String, Double> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingDouble(distances::get));

        for (String airport : graph.keySet()) {
            distances.put(airport, Double.POSITIVE_INFINITY);
        }
        distances.put(source, 0.0);
        pq.add(source);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            if (current.equals(destination)) break;

            for (Edge edge : graph.getOrDefault(current, new ArrayList<>())) {
                double newDist = distances.get(current) + edge.distance;
                if (newDist < distances.get(edge.destination)) {
                    distances.put(edge.destination, newDist);
                    previous.put(edge.destination, current);
                    pq.add(edge.destination);
                }
            }
        }

        // Reconstruct path
        List<String> path = new ArrayList<>();
        for (String at = destination; at != null; at = previous.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);

        // Prepare result
        Map<String, Object> result = new HashMap<>();
        if (path.size() == 1 && !path.get(0).equals(source)) {
            result.put("path", Collections.emptyList());
            result.put("distance", "No route found");
        } else {
            result.put("path", path);
            result.put("distance", distances.get(destination));
        }

        return result;
    }
}
