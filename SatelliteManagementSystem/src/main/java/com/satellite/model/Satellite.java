package com.satellite.model;

import java.time.LocalDate;

public abstract class Satellite {

    private int satelliteId;
    private String satelliteCode;
    private String satelliteName;
    private int organizationId;
    private LocalDate launchDate;
    private String operationalStatus;

    public Satellite(int satelliteId, String satelliteCode,
                     String satelliteName, int organizationId,
                     LocalDate launchDate, String operationalStatus) {

        this.satelliteId = satelliteId;
        this.satelliteCode = satelliteCode;
        this.satelliteName = satelliteName;
        this.organizationId = organizationId;
        this.launchDate = launchDate;
        this.operationalStatus = operationalStatus;
    }

    public int getSatelliteId() {
        return satelliteId;
    }

    public String getSatelliteCode() {
        return satelliteCode;
    }

    public String getSatelliteName() {
        return satelliteName;
    }

    public int getOrganizationId() {
        return organizationId;
    }

    public LocalDate getLaunchDate() {
        return launchDate;
    }

    public String getOperationalStatus() {
        return operationalStatus;
    }

    public void setOperationalStatus(String operationalStatus) {
        this.operationalStatus = operationalStatus;
    }

    public abstract String getSatelliteType();

    public void displayDetails() {

        System.out.println("Satellite ID: " + satelliteId);
        System.out.println("Satellite Name: " + satelliteName);
        System.out.println("Satellite Type: " + getSatelliteType());
        System.out.println("Operational Status: " + operationalStatus);
    }
    @Override
    public String toString() {
        return getSatelliteName() + " (ID: " + getSatelliteId() + ")";
    }
}