
package com.dentalclinic.repository;

import com.dentalclinic.model.Invoice;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvoiceRepository {

    List<Invoice> findAll();

    Optional<Invoice> findById(int invoiceId);

    Optional<Invoice> findByAppointmentId(int appointmentId);

    List<Invoice> findByPatientId(int patientId);

    List<Invoice> findByStatus(String invoiceStatus);

    List<Invoice> findByDate(LocalDate invoiceDate);

    boolean save(Invoice invoice);

    boolean update(Invoice invoice);

    boolean delete(int invoiceId);
}
