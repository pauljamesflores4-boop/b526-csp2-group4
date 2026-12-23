
package com.dentalclinic.model;

import java.math.BigDecimal;

public class AppointmentService {

    private int appointmentServiceId;
    private int appointmentId;
    private int serviceId;
    private int quantity;
    private BigDecimal servicePrice;

    // Default constructor
    public AppointmentService() {
    }

    // Parameterized constructor
    public AppointmentService(int appointmentServiceId, int appointmentId,
                              int serviceId, int quantity,
                              BigDecimal servicePrice) {
        this.appointmentServiceId = appointmentServiceId;
        this.appointmentId = appointmentId;
        this.serviceId = serviceId;
        this.quantity = quantity;
        this.servicePrice = servicePrice;
    }

    // Getters and Setters
    public int getAppointmentServiceId() {
        return appointmentServiceId;
    }

    public void setAppointmentServiceId(int appointmentServiceId) {
        this.appointmentServiceId = appointmentServiceId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getServicePrice() {
        return servicePrice;
    }

    public void setServicePrice(BigDecimal servicePrice) {
        this.servicePrice = servicePrice;
    }

    @Override
    public String toString() {
        return "AppointmentService{" +
                "appointmentServiceId=" + appointmentServiceId +
                ", appointmentId=" + appointmentId +
                ", serviceId=" + serviceId +
                ", quantity=" + quantity +
                ", servicePrice=" + servicePrice +
                '}';
    }
}
