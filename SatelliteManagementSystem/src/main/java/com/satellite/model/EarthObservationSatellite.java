package com.satellite.model;

import java.time.LocalDate;

public class EarthObservationSatellite extends Satellite {

    public EarthObservationSatellite(int id, String code,
                                     String name, int orgId,
                                     LocalDate launchDate, String status) {

        super(id, code, name, orgId, launchDate, status);
    }

    @Override
    public String getSatelliteType() {
        return "Earth Observation";
    }
}