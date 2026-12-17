package com.satellite.model;

public interface Trackable {

    void startTracking();

    void stopTracking();

    String getTrackingStatus();
}