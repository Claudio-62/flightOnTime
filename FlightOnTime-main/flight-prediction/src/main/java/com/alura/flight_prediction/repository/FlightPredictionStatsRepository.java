package com.alura.flight_prediction.repository;

import com.alura.flight_prediction_stats.FlightPredictionStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightPredictionStatsRepository
        extends JpaRepository<FlightPredictionStats, Long> {

    long countByPredictedDelayTrue();

    long countByPredictedDelayFalse();

    @Query("""
        SELECT AVG(f.delayMinutes)
        FROM FlightPredictionStats f
        WHERE f.predictedDelay = true
    """)
    Double averageDelayMinutes();

    @Query("""
        SELECT f.airline, COUNT(f)
        FROM FlightPredictionStats f
        GROUP BY f.airline
    """)
    List<Object[]> countByAirline();
}
