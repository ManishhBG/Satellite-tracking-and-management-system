package com.satellite.model;

public class Organization {

    private int organizationId;
    private String organizationName;
    private String country;
    private String organizationType;

    public Organization(int organizationId, String organizationName,
                        String country, String organizationType) {

        this.organizationId = organizationId;
        this.organizationName = organizationName;
        this.country = country;
        this.organizationType = organizationType;
    }

    public int getOrganizationId() {
        return organizationId;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public String getCountry() {
        return country;
    }

    public String getOrganizationType() {
        return organizationType;
    }

    public void displayOrganization() {
        System.out.println("Organization: " + organizationName);
        System.out.println("Country: " + country);
        System.out.println("Type: " + organizationType);
    }
}