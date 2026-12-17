package com.satellite.dao;

import com.satellite.database.DBConnection;
import com.satellite.model.Mission;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MissionDAO {

    public List<Mission> getAllMissions() throws SQLException {

        List<Mission> missions = new ArrayList<>();

        String query =
                "SELECT m.*, s.satellite_name AS satellite_name " +
                        "FROM missions m " +
                        "LEFT JOIN satellites s " +
                        "ON m.satellite_id = s.satellite_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mission mission = new Mission(
                        rs.getInt("mission_id"),
                        rs.getObject("satellite_id", Integer.class),
                        rs.getString("mission_name"),
                        rs.getString("mission_type"),
                        rs.getDate("start_date"),
                        rs.getDate("end_date"),
                        rs.getString("mission_status")
                );

                mission.setSatelliteName(
                        rs.getString("satellite_name")
                );

                missions.add(mission);
            }
        }

        return missions;
    }

    public void addMission(Mission mission) throws SQLException {

        String query = "INSERT INTO missions " +
                "(satellite_id, mission_name, mission_type, " +
                "start_date, end_date, mission_status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (mission.getSatelliteId() == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, mission.getSatelliteId());
            }

            ps.setString(2, mission.getMissionName());
            ps.setString(3, mission.getMissionType());
            ps.setDate(4, mission.getStartDate());
            ps.setDate(5, mission.getEndDate());
            ps.setString(6, mission.getMissionStatus());

            ps.executeUpdate();
        }
    }

    public void updateMission(Mission mission) throws SQLException {

        String query = "UPDATE missions SET " +
                "satellite_id=?, mission_name=?, mission_type=?, " +
                "start_date=?, end_date=?, mission_status=? " +
                "WHERE mission_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            if (mission.getSatelliteId() == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, mission.getSatelliteId());
            }

            ps.setString(2, mission.getMissionName());
            ps.setString(3, mission.getMissionType());
            ps.setDate(4, mission.getStartDate());
            ps.setDate(5, mission.getEndDate());
            ps.setString(6, mission.getMissionStatus());
            ps.setInt(7, mission.getMissionId());

            ps.executeUpdate();
        }
    }

    public void deleteMission(int missionId) throws SQLException {

        String query = "DELETE FROM missions WHERE mission_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, missionId);

            ps.executeUpdate();
        }
    }
}