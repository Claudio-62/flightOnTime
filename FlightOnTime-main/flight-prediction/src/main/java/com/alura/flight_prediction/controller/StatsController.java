package com.alura.flight_prediction.controller;


import com.alura.flight_prediction.repository.FlightPredictionStatsRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final FlightPredictionStatsRepository repository;

    public StatsController(FlightPredictionStatsRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return Map.of(
                "total", repository.count(),
                "delayed", repository.countByPredictedDelayTrue(),
                "onTime", repository.countByPredictedDelayFalse(),
                "avgDelay", repository.averageDelayMinutes()
        );
    }
}
