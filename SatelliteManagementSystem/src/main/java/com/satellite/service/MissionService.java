package com.satellite.service;

import com.satellite.dao.MissionDAO;
import com.satellite.model.Mission;

import java.sql.SQLException;
import java.util.List;

public class MissionService {

    private final MissionDAO missionDAO;

    public MissionService() {

        missionDAO = new MissionDAO();
    }

    public List<Mission> getAllMissions() throws SQLException {

        return missionDAO.getAllMissions();
    }

    public void addMission(Mission mission) throws SQLException {

        missionDAO.addMission(mission);
    }

    public void updateMission(Mission mission) throws SQLException {

        missionDAO.updateMission(mission);
    }

    public void deleteMission(int missionId) throws SQLException {

        missionDAO.deleteMission(missionId);
    }
}