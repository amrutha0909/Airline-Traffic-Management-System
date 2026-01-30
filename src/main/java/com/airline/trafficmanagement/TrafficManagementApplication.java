package com.airline.trafficmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import com.airline.trafficmanagement.service.PathFindingService;
@SpringBootApplication

public class TrafficManagementApplication {
    private final PathFindingService pathFindingService;
    public TrafficManagementApplication(PathFindingService pathFindingService){
        this.pathFindingService=pathFindingService;
    }
    public static void main(String[] args) {
        SpringApplication.run(TrafficManagementApplication.class, args);
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:3000","http://localhost:5173")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}


