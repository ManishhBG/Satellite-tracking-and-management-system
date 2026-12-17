package com.satellite.service;

import com.satellite.dao.OrbitDAO;
import com.satellite.model.Orbit;

import java.util.List;

public class OrbitService {

    private final OrbitDAO orbitDAO = new OrbitDAO();

    public List<Orbit> getAllOrbits() {
        return orbitDAO.getAllOrbits();
    }

    public boolean addOrbit(Orbit orbit) {
        return orbitDAO.addOrbit(orbit);
    }

    public boolean updateOrbit(Orbit orbit) {
        return orbitDAO.updateOrbit(orbit);
    }

    public boolean deleteOrbit(int orbitId) {
        return orbitDAO.deleteOrbit(orbitId);
    }
}