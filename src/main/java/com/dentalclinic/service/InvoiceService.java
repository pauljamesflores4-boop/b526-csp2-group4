
package com.dentalclinic.service;

import com.dentalclinic.model.Invoice;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvoiceService {

    List<Invoice> getAllInvoices();
    Optional<Invoice> getInvoiceById(int invoiceId);
    Optional<Invoice> getInvoiceByAppointmentId(int appointmentId);
    List<Invoice> getInvoicesByPatientId(int patientId);
    List<Invoice> getInvoicesByStatus(String invoiceStatus);
    List<Invoice> getInvoicesByDate(LocalDate invoiceDate);
    boolean generateInvoice(int appointmentId);
    boolean updateInvoice(Invoice invoice);
    boolean deleteInvoice(int invoiceId);
}
