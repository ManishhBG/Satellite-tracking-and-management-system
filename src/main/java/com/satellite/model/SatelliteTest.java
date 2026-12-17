package com.satellite.model;

import java.time.LocalDate;

public class SatelliteTest {

    public static void main(String[] args) {

        Satellite s1 = new WeatherSatellite(
                1, "SAT001", "INSAT-3D", 1,
                LocalDate.of(2013, 7, 26), "Active"
        );

        Satellite s2 = new CommunicationSatellite(
                2, "SAT002", "GSAT-30", 1,
                LocalDate.of(2020, 1, 17), "Active"
        );

        Satellite s3 = new EarthObservationSatellite(
                3, "SAT003", "Cartosat-2", 1,
                LocalDate.of(2007, 1, 10), "Active"
        );

        Satellite[] satellites = {s1, s2, s3};

        for (Satellite satellite : satellites) {

            satellite.displayDetails();

            System.out.println("------------------------");
        }
    }
}