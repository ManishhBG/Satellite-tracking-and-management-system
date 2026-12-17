package com.satellite.dao;

import com.satellite.database.DBConnection;
import com.satellite.model.Satellite;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SatelliteDAO {

    // Retrieve all satellites
    public List<Satellite> getAllSatellites() {

        List<Satellite> satellites = new ArrayList<>();

        String query = """
                SELECT s.satellite_id,
                       s.satellite_code,
                       s.satellite_name,
                       s.organization_id,
                       s.launch_date,
                       s.operational_status,
                       s.satellite_type
                FROM satellites s
                ORDER BY s.satellite_id
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String type = rs.getString("satellite_type");

                Satellite satellite = createSatellite(
                        rs.getInt("satellite_id"),
                        rs.getString("satellite_code"),
                        rs.getString("satellite_name"),
                        rs.getInt("organization_id"),
                        rs.getDate("launch_date") == null
                                ? null
                                : rs.getDate("launch_date").toLocalDate(),
                        rs.getString("operational_status"),
                        type
                );

                satellites.add(satellite);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return satellites;
    }

    // Create the correct satellite object
    private Satellite createSatellite(
            int id, String code, String name,
            int organizationId, java.time.LocalDate launchDate,
            String status, String type) {

        return switch (type) {

            case "Weather" -> new com.satellite.model.WeatherSatellite(
                    id, code, name, organizationId, launchDate, status);

            case "Communication" -> new com.satellite.model.CommunicationSatellite(
                    id, code, name, organizationId, launchDate, status);

            case "Earth Observation" -> new com.satellite.model.EarthObservationSatellite(
                    id, code, name, organizationId, launchDate, status);

            default -> null;
        };
    }

    // Search satellite by name
    public Satellite searchSatellite(String name) {

        for (Satellite satellite : getAllSatellites()) {

            if (satellite.getSatelliteName()
                    .equalsIgnoreCase(name)) {

                return satellite;
            }
        }

        return null;
    }

    // Count total satellites
    public int getSatelliteCount() {

        String query = "SELECT COUNT(*) FROM satellites";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    // ADD SATELLITE
    public boolean addSatellite(
            String code,
            String name,
            int organizationId,
            java.time.LocalDate launchDate,
            String status,
            String type) {

        String query = """
            INSERT INTO satellites
            (satellite_code, satellite_name, organization_id,
             launch_date, operational_status, satellite_type)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, code);
            ps.setString(2, name);
            ps.setInt(3, organizationId);

            if (launchDate == null) {
                ps.setNull(4, java.sql.Types.DATE);
            } else {
                ps.setDate(4, java.sql.Date.valueOf(launchDate));
            }

            ps.setString(5, status);
            ps.setString(6, type);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // UPDATE SATELLITE
    public boolean updateSatellite(
            int id,
            String code,
            String name,
            int organizationId,
            java.time.LocalDate launchDate,
            String status,
            String type) {

        String query = """
            UPDATE satellites
            SET satellite_code = ?,
                satellite_name = ?,
                organization_id = ?,
                launch_date = ?,
                operational_status = ?,
                satellite_type = ?
            WHERE satellite_id = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, code);
            ps.setString(2, name);
            ps.setInt(3, organizationId);

            if (launchDate == null) {
                ps.setNull(4, java.sql.Types.DATE);
            } else {
                ps.setDate(4, java.sql.Date.valueOf(launchDate));
            }

            ps.setString(5, status);
            ps.setString(6, type);
            ps.setInt(7, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // DELETE SATELLITE
    public boolean deleteSatellite(int id) {

        String query =
                "DELETE FROM satellites WHERE satellite_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}