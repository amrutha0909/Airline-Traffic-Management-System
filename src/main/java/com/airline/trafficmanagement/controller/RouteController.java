package com.airline.trafficmanagement.controller;

import com.airline.trafficmanagement.service.RouteService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping("/shortest")
    public Map<String, Object> getShortestRoute(
            @RequestParam String source,
            @RequestParam String destination) {
        return routeService.findShortestPath(source, destination);
    }
}
