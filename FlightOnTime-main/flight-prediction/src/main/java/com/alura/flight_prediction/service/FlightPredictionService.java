package com.alura.flight_prediction.service;

import com.alura.flight_prediction.dto.PredictionRequest;
import com.alura.flight_prediction.repository.FlightPredictionStatsRepository;
import com.alura.flight_prediction_stats.FlightPredictionStats;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class FlightPredictionService {

    private final FlightPredictionStatsRepository repository;

    public FlightPredictionService(FlightPredictionStatsRepository repository) {
        this.repository = repository;
    }

    public PredictionResponse predict(PredictionRequest request) {

        boolean delay = Math.random() > 0.5;
        int minutes = delay ? 15 : 0;

        FlightPredictionStats stats = new FlightPredictionStats();


        stats.setFlightNumber(request.getFlightNumber());
        stats.setAirline(request.getAirline());
        stats.setOrigin(request.getOrigin());
        stats.setDestination(request.getDestination());
        stats.setPredictedDelay(delay);
        stats.setDelayMinutes(minutes);
        stats.setPredictionDate(LocalDate.now());

        repository.save(stats);

        return new PredictionResponse(delay, minutes);
    }
}
