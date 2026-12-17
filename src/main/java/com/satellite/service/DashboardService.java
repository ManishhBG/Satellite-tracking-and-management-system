package com.satellite.service;

import com.satellite.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardService {

    public int getTotalSatellites() {
        return getCount("SELECT COUNT(*) FROM satellites");
    }

    public int getActiveSatellites() {
        return getCount(
                "SELECT COUNT(*) FROM satellites WHERE operational_status = 'Active'"
        );
    }

    public int getTotalMissions() {
        return getCount("SELECT COUNT(*) FROM missions");
    }

    public int getTotalOrbits() {
        return getCount("SELECT COUNT(*) FROM orbits");
    }

    private int getCount(String query) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet result = statement.executeQuery()) {

            if (result.next()) {
                return result.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}