package com.satellite.database;

import com.satellite.model.Satellite;
import com.satellite.service.SatelliteService;

public class DatabaseTest {

    public static void main(String[] args) {

        SatelliteService service = new SatelliteService();

        System.out.println("================================");
        System.out.println("SATELLITE DATABASE TEST");
        System.out.println("================================");

        System.out.println(
                "Total Satellites: " + service.getTotalSatellites()
        );

        System.out.println("\nSATELLITE RECORDS");

        for (Satellite satellite : service.getAllSatellites()) {

            satellite.displayDetails();

            System.out.println("------------------------");
        }
    }
}