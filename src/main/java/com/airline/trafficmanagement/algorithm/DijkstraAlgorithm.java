package com.airline.trafficmanagement.algorithm;

import com.airline.trafficmanagement.model.Flight;
import java.util.*;

import org.springframework.stereotype.Component;

@Component
/**
 * Dijkstra’s algorithm to find the shortest path between airports.
 * Builds a weighted directed graph from Flight objects.
 */
public class DijkstraAlgorithm {

    // airportCode -> list of outgoing edges (adjacency list)
    private final Map<String, List<Edge>> graph = new HashMap<>();

    // To keep the computed distances accessible after running Dijkstra
    private final Map<String, Double> distances = new HashMap<>();

    /**
     * Build the graph from a list of Flight entities.
     * Each Flight is a directed edge: departureAirport -> arrivalAirport.
     */
    public void buildGraphFromFlights(List<Flight> flights) {
        graph.clear();

        for (Flight f : flights) {
            String from = f.getDepartureAirport();
            String to = f.getArrivalAirport();

            // You can replace cost = 1.0 with the actual flight duration or distance.
            graph.computeIfAbsent(from, k -> new ArrayList<>())
                 .add(new Edge(to, 1.0));

            // Ensure all airports exist as nodes even if they have no outgoing flights
            graph.putIfAbsent(to, graph.getOrDefault(to, new ArrayList<>()));
        }
    }

    /**
     * Compute and return both the shortest path and its total distance.
     */
    public Map<String, Object> findShortestPath(String start, String goal) {
        if (start == null || goal == null) {
            return Map.of("path", Collections.emptyList(), "distance", Double.POSITIVE_INFINITY);
        }

        distances.clear(); // reset distances before running Dijkstra
        Map<String, String> prev = new HashMap<>(); // for path reconstruction

        // Initialize all distances to infinity
        for (String node : graph.keySet()) {
            distances.put(node, Double.POSITIVE_INFINITY);
        }

        distances.put(start, 0.0); // distance to source = 0

        // Min-heap priority queue (smallest distance at top)
        PriorityQueue<QueueNode> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.dist));
        pq.add(new QueueNode(start, 0.0));

        Set<String> visited = new HashSet<>();

        // Standard Dijkstra loop
        while (!pq.isEmpty()) {
            QueueNode current = pq.poll();
            String u = current.airport;

            if (visited.contains(u)) continue;
            visited.add(u);

            if (u.equals(goal)) break; // Stop early if destination reached

            for (Edge edge : graph.getOrDefault(u, Collections.emptyList())) {
                String v = edge.getDestination();
                double weight = edge.getCost();

                // Relaxation step
                double alt = distances.get(u) + weight;
                if (alt < distances.getOrDefault(v, Double.POSITIVE_INFINITY)) {
                    distances.put(v, alt);
                    prev.put(v, u);
                    pq.add(new QueueNode(v, alt));
                }
            }
        }

        // Reconstruct shortest path
        List<String> path = new ArrayList<>();
        String cur = goal;
        while (cur != null && prev.containsKey(cur)) {
            path.add(cur);
            cur = prev.get(cur);
        }

        if (cur != null && cur.equals(start)) {
            path.add(start);
        }
        Collections.reverse(path);

        // Return both path and distance as a JSON-friendly map
        double totalDistance = distances.getOrDefault(goal, Double.POSITIVE_INFINITY);
        return Map.of(
                "path", path,
                "distance", totalDistance
        );
    }

    // Helper class for edges
    public static class Edge {
        private final String destination;
        private final double cost;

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

    // Helper class for priority queue nodes
    private static class QueueNode {
        String airport;
        double dist;
        QueueNode(String airport, double dist) {
            this.airport = airport;
            this.dist = dist;
        }
    }
}
