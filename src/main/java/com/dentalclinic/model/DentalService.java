
package com.dentalclinic.model;

import java.math.BigDecimal;

public class DentalService {

    private int serviceId;
    private String serviceName;
    private String description;
    private BigDecimal serviceFee;
    private String status;

    // Default constructor
    public DentalService() {
    }

    // Parameterized constructor
    public DentalService(
            int serviceId,
            String serviceName,
            String description,
            BigDecimal serviceFee,
            String status) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.description = description;
        this.serviceFee = serviceFee;
        this.status = status;
    }

    // Getters and Setters
    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(BigDecimal serviceFee) {
        this.serviceFee = serviceFee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "DentalService{" +
                "serviceId=" + serviceId +
                ", serviceName='" + serviceName + '\'' +
                ", description='" + description + '\'' +
                ", serviceFee=" + serviceFee +
                ", status='" + status + '\'' +
                '}';
    }
}
