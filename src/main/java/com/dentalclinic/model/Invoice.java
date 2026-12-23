
package com.dentalclinic.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Invoice {

    private int invoiceId;
    private int appointmentId;
    private int patientId;
    private LocalDate invoiceDate;
    private BigDecimal totalAmount;
    private String invoiceStatus;

    // Default constructor
    public Invoice() {
    }

    // Parameterized constructor
    public Invoice(int invoiceId, int appointmentId, int patientId,
                   LocalDate invoiceDate, BigDecimal totalAmount,
                   String invoiceStatus) {
        this.invoiceId = invoiceId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.invoiceStatus = invoiceStatus;
    }

    // Getters and Setters
    public int getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getInvoiceStatus() {
        return invoiceStatus;
    }

    public void setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "invoiceId=" + invoiceId +
                ", appointmentId=" + appointmentId +
                ", patientId=" + patientId +
                ", invoiceDate=" + invoiceDate +
                ", totalAmount=" + totalAmount +
                ", invoiceStatus='" + invoiceStatus + '\'' +
                '}';
    }
}
