package com.satellite.service;

import com.satellite.dao.SatelliteDAO;
import com.satellite.model.Satellite;

import java.util.List;

public class SatelliteService {

    private final SatelliteDAO satelliteDAO;

    public SatelliteService() {
        satelliteDAO = new SatelliteDAO();
    }

    public List<Satellite> getAllSatellites() {
        return satelliteDAO.getAllSatellites();
    }

    public Satellite searchSatellite(String name) {

        if (name == null || name.isBlank()) {
            return null;
        }

        return satelliteDAO.searchSatellite(name);
    }

    public int getTotalSatellites() {
        return satelliteDAO.getSatelliteCount();
    }
    public boolean addSatellite(
            String code,
            String name,
            int organizationId,
            java.time.LocalDate launchDate,
            String status,
            String type) {

        return satelliteDAO.addSatellite(
                code, name, organizationId,
                launchDate, status, type
        );
    }


    public boolean updateSatellite(
            int id,
            String code,
            String name,
            int organizationId,
            java.time.LocalDate launchDate,
            String status,
            String type) {

        return satelliteDAO.updateSatellite(
                id, code, name, organizationId,
                launchDate, status, type
        );
    }


    public boolean deleteSatellite(int id) {

        return satelliteDAO.deleteSatellite(id);
    }
}