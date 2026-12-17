package com.satellite.dao;

import com.satellite.database.DBConnection;
import com.satellite.model.Orbit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrbitDAO {

    public List<Orbit> getAllOrbits() {

        List<Orbit> orbits = new ArrayList<>();

        String query = "SELECT * FROM orbits";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Orbit orbit = new Orbit(
                        rs.getInt("orbit_id"),
                        rs.getInt("satellite_id"),
                        rs.getString("orbit_type"),
                        rs.getDouble("altitude_km"),
                        rs.getDouble("inclination"),
                        rs.getDouble("orbital_period_minutes"),
                        rs.getDouble("eccentricity")
                );

                orbits.add(orbit);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orbits;
    }

    public boolean addOrbit(Orbit orbit) {

        String query = """
                INSERT INTO orbits
                (satellite_id, orbit_type, altitude_km,
                inclination, orbital_period_minutes, eccentricity)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orbit.getSatelliteId());
            ps.setString(2, orbit.getOrbitType());
            ps.setDouble(3, orbit.getAltitude());
            ps.setDouble(4, orbit.getInclination());
            ps.setDouble(5, orbit.getOrbitalPeriod());
            ps.setDouble(6, orbit.getEccentricity());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteOrbit(int orbitId) {

        String query = "DELETE FROM orbits WHERE orbit_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orbitId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateOrbit(Orbit orbit) {

        String query = """
                UPDATE orbits
                SET satellite_id = ?,
                    orbit_type = ?,
                    altitude_km = ?,
                    inclination = ?,
                    orbital_period_minutes = ?,
                    eccentricity = ?
                WHERE orbit_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, orbit.getSatelliteId());
            ps.setString(2, orbit.getOrbitType());
            ps.setDouble(3, orbit.getAltitude());
            ps.setDouble(4, orbit.getInclination());
            ps.setDouble(5, orbit.getOrbitalPeriod());
            ps.setDouble(6, orbit.getEccentricity());
            ps.setInt(7, orbit.getOrbitId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}