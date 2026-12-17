package com.satellite.service;

import com.satellite.model.SatellitePosition;

import java.util.ArrayList;
import java.util.List;

public class TrackingSimulationService {

    private double time = 0;

    public List<SatellitePosition> getSatellitePositions() {

        List<SatellitePosition> positions = new ArrayList<>();

        for (int i = 1; i <= 8; i++) {

            double angle = time + (i * 0.8);

            double latitude = 60 * Math.sin(angle);

            double longitude = 150 * Math.cos(angle);

            double altitude = 400 + (i * 150);

            double velocity = 27000 + (i * 100);

            positions.add(new SatellitePosition(
                    i,
                    "SAT-" + String.format("%03d", i),
                    latitude,
                    longitude,
                    altitude,
                    velocity,
                    "ACTIVE"
            ));
        }

        time += 0.15;

        return positions;
    }
}