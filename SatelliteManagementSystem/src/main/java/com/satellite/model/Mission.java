package com.satellite.model;

import java.sql.Date;

public class Mission {

    private int missionId;
    private Integer satelliteId;
    private String missionName;
    private String missionType;
    private Date startDate;
    private Date endDate;
    private String missionStatus;
    private String satelliteName;

    public Mission(int missionId, String missionName,
                   String missionType, Date startDate,
                   Date endDate, String missionStatus) {

        this(missionId, null, missionName, missionType,
                startDate, endDate, missionStatus);
    }

    public Mission(int missionId, Integer satelliteId,
                   String missionName, String missionType,
                   Date startDate, Date endDate,
                   String missionStatus) {

        this.missionId = missionId;
        this.satelliteId = satelliteId;
        this.missionName = missionName;
        this.missionType = missionType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.missionStatus = missionStatus;
    }

    public int getMissionId() {
        return missionId;
    }

    public Integer getSatelliteId() {
        return satelliteId;
    }

    public String getMissionName() {
        return missionName;
    }

    public String getMissionType() {
        return missionType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String getMissionStatus() {
        return missionStatus;
    }

    public void setMissionStatus(String missionStatus) {
        this.missionStatus = missionStatus;
    }

    public void setSatelliteId(Integer satelliteId) {
        this.satelliteId = satelliteId;
    }
    public String getSatelliteName() {
        return satelliteName;
    }

    public void setSatelliteName(String satelliteName) {
        this.satelliteName = satelliteName;
    }
}