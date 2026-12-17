package com.satellite.model;

public class SatellitePosition {

    private int satelliteId;
    private String satelliteName;
    private double latitude;
    private double longitude;
    private double altitude;
    private double velocity;
    private String status;

    public SatellitePosition(int satelliteId, String satelliteName,
                             double latitude, double longitude,
                             double altitude, double velocity,
                             String status) {

        this.satelliteId = satelliteId;
        this.satelliteName = satelliteName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = altitude;
        this.velocity = velocity;
        this.status = status;
    }

    public int getSatelliteId() {
        return satelliteId;
    }

    public String getSatelliteName() {
        return satelliteName;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double getAltitude() {
        return altitude;
    }

    public double getVelocity() {
        return velocity;
    }

    public String getStatus() {
        return status;
    }
}