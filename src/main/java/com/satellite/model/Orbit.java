package com.satellite.model;

public class Orbit {

    private int orbitId;
    private int satelliteId;
    private String orbitType;
    private double altitude;
    private double inclination;
    private double orbitalPeriod;
    private double eccentricity;

    public Orbit(int orbitId, int satelliteId, String orbitType,
                 double altitude, double inclination,
                 double orbitalPeriod, double eccentricity) {

        this.orbitId = orbitId;
        this.satelliteId = satelliteId;
        this.orbitType = orbitType;
        this.altitude = altitude;
        this.inclination = inclination;
        this.orbitalPeriod = orbitalPeriod;
        this.eccentricity = eccentricity;
    }

    public int getOrbitId() {
        return orbitId;
    }

    public String getOrbitType() {
        return orbitType;
    }

    public double getAltitude() {
        return altitude;
    }

    public double getInclination() {
        return inclination;
    }

    public double getOrbitalPeriod() {
        return orbitalPeriod;
    }

    public double getEccentricity() {
        return eccentricity;
    }

    public void displayOrbitDetails() {
        System.out.println("Orbit Type: " + orbitType);
        System.out.println("Altitude: " + altitude + " km");
        System.out.println("Inclination: " + inclination);
        System.out.println("Orbital Period: " + orbitalPeriod + " minutes");
    }
    public int getSatelliteId() {
        return satelliteId;
    }
}