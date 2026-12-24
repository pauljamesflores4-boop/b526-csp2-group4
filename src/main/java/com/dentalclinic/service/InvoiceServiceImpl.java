package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.model.AppointmentService;
import com.dentalclinic.model.Invoice;
import com.dentalclinic.repository.AppointmentRepository;
import com.dentalclinic.repository.AppointmentServiceRepository;
import com.dentalclinic.repository.InvoiceRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final AppointmentRepository appointmentRepository;
    private final AppointmentServiceRepository appointmentServiceRepository;

    public InvoiceServiceImpl(
            InvoiceRepository invoiceRepository,
            AppointmentRepository appointmentRepository,
            AppointmentServiceRepository appointmentServiceRepository) {

        this.invoiceRepository = invoiceRepository;
        this.appointmentRepository = appointmentRepository;
        this.appointmentServiceRepository = appointmentServiceRepository;
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public Optional<Invoice> getInvoiceById(int invoiceId) {

        if (invoiceId <= 0) {
            return Optional.empty();
        }

        return invoiceRepository.findById(invoiceId);
    }

    @Override
    public Optional<Invoice> getInvoiceByAppointmentId(int appointmentId) {

        if (appointmentId <= 0) {
            return Optional.empty();
        }

        return invoiceRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public List<Invoice> getInvoicesByPatientId(int patientId) {

        if (patientId <= 0) {
            return List.of();
        }

        return invoiceRepository.findByPatientId(patientId);
    }

    @Override
    public List<Invoice> getInvoicesByStatus(String invoiceStatus) {

        if (!isValidStatus(invoiceStatus)) {
            return List.of();
        }

        return invoiceRepository.findByStatus(invoiceStatus);
    }

    @Override
    public List<Invoice> getInvoicesByDate(LocalDate invoiceDate) {

        if (invoiceDate == null) {
            return List.of();
        }

        return invoiceRepository.findByDate(invoiceDate);
    }

    @Override
    public boolean generateInvoice(int appointmentId) {

        if (appointmentId <= 0) {
            return false;
        }

        Optional<Appointment> appointmentOptional =
                appointmentRepository.findById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            return false;
        }

        Appointment appointment = appointmentOptional.get();

        if (!"Completed".equals(appointment.getAppointmentStatus())) {
            return false;
        }

        if (invoiceRepository.findByAppointmentId(appointmentId).isPresent()) {
            return false;
        }

        List<AppointmentService> services =
                appointmentServiceRepository.findByAppointmentId(appointmentId);

        if (services.isEmpty()) {
            return false;
        }

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (AppointmentService service : services) {

            if (service.getQuantity() <= 0 ||
                    service.getServicePrice() == null ||
                    service.getServicePrice().signum() < 0) {
                return false;
            }

            BigDecimal subtotal = service.getServicePrice()
                    .multiply(BigDecimal.valueOf(service.getQuantity()));

            totalAmount = totalAmount.add(subtotal);
        }

        if (totalAmount.signum() <= 0) {
            return false;
        }

        Invoice invoice = new Invoice();

        invoice.setAppointmentId(appointment.getAppointmentId());
        invoice.setPatientId(appointment.getPatientId());
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setTotalAmount(totalAmount);
        invoice.setInvoiceStatus("Unpaid");

        return invoiceRepository.save(invoice);
    }

    @Override
    public boolean updateInvoice(Invoice invoice) {

        if (!isValidInvoice(invoice) ||
                invoice.getInvoiceId() <= 0) {
            return false;
        }

        if (invoiceRepository.findById(
                invoice.getInvoiceId()).isEmpty()) {
            return false;
        }

        Optional<Appointment> appointmentOptional =
                appointmentRepository.findById(
                        invoice.getAppointmentId());

        if (appointmentOptional.isEmpty()) {
            return false;
        }

        if (appointmentOptional.get().getPatientId()
                != invoice.getPatientId()) {
            return false;
        }

        Optional<Invoice> existingInvoice =
                invoiceRepository.findByAppointmentId(
                        invoice.getAppointmentId());

        if (existingInvoice.isPresent() &&
                existingInvoice.get().getInvoiceId()
                        != invoice.getInvoiceId()) {
            return false;
        }

        return invoiceRepository.update(invoice);
    }

    @Override
    public boolean deleteInvoice(int invoiceId) {

        if (invoiceId <= 0) {
            return false;
        }

        if (invoiceRepository.findById(invoiceId).isEmpty()) {
            return false;
        }

        return invoiceRepository.delete(invoiceId);
    }

    private boolean isValidInvoice(Invoice invoice) {

        if (invoice == null) {
            return false;
        }

        if (invoice.getAppointmentId() <= 0 ||
                invoice.getPatientId() <= 0) {
            return false;
        }

        if (invoice.getInvoiceDate() == null ||
                invoice.getTotalAmount() == null) {
            return false;
        }

        if (invoice.getTotalAmount().signum() <= 0) {
            return false;
        }

        return isValidStatus(invoice.getInvoiceStatus());
    }

    private boolean isValidStatus(String status) {

        return "Unpaid".equals(status) ||
                "Partially Paid".equals(status) ||
                "Paid".equals(status);
    }
}
