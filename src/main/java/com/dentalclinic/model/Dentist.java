
package com.dentalclinic.model;

public class Dentist {

    private int dentistId;
    private int userId;
    private String specialization;
    private String licenseNumber;
    private String availability;

    // Default Constructor
    public Dentist() {
    }

    // Parameterized Constructor
    public Dentist(int dentistId, int userId,
                   String specialization,
                   String licenseNumber,
                   String availability) {

        this.dentistId = dentistId;
        this.userId = userId;
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.availability = availability;
    }

    // Getters and Setters
    public int getDentistId() {
        return dentistId;
    }

    public void setDentistId(int dentistId) {
        this.dentistId = dentistId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "Dentist{" +
                "dentistId=" + dentistId +
                ", userId=" + userId +
                ", specialization='" + specialization + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", availability='" + availability + '\'' +
                '}';
    }
}
