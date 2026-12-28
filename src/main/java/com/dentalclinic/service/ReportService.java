package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.model.AppointmentService;
import com.dentalclinic.model.DentalService;
import com.dentalclinic.model.Invoice;
import com.dentalclinic.model.Payment;
import com.dentalclinic.repository.AppointmentRepository;
import com.dentalclinic.repository.AppointmentServiceRepository;
import com.dentalclinic.repository.DentalServiceRepository;
import com.dentalclinic.repository.InvoiceRepository;
import com.dentalclinic.repository.PatientRepository;
import com.dentalclinic.repository.PaymentRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final AppointmentServiceRepository appointmentServiceRepository;
    private final DentalServiceRepository dentalServiceRepository;

    public ReportService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            InvoiceRepository invoiceRepository,
            PaymentRepository paymentRepository,
            AppointmentServiceRepository appointmentServiceRepository,
            DentalServiceRepository dentalServiceRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.appointmentServiceRepository = appointmentServiceRepository;
        this.dentalServiceRepository = dentalServiceRepository;
    }

    public List<Appointment> getDailyAppointments(LocalDate date) {
        if (date == null) {
            return List.of();
        }

        return appointmentRepository.findByDate(date);
    }

    public List<Appointment> getMonthlyAppointments(YearMonth month) {

        if (month == null) {
            return List.of();
        }

        return appointmentRepository.findAll()
                .stream()
                .filter(appointment ->
                        appointment.getAppointmentDate() != null &&
                                YearMonth.from(appointment.getAppointmentDate())
                                        .equals(month))
                .collect(Collectors.toList());
    }

    public int getTotalPatients() {
        return patientRepository.findAll().size();
    }

    public BigDecimal getTotalRevenue(
            LocalDate startDate, LocalDate endDate) {

        if (!isValidDateRange(startDate, endDate)) {
            return BigDecimal.ZERO;
        }

        return paymentRepository.findAll()
                .stream()
                .filter(payment ->
                        payment.getPaymentDate() != null &&
                                !payment.getPaymentDate().isBefore(startDate) &&
                                !payment.getPaymentDate().isAfter(endDate))
                .map(Payment::getAmountPaid)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    public BigDecimal getTotalUnpaidBalance() {
        BigDecimal totalBalance = BigDecimal.ZERO;

        List<Invoice> invoices = invoiceRepository.findAll();

        for (Invoice invoice : invoices) {
            if (invoice.getTotalAmount() == null) {
                continue;
            }

            BigDecimal totalPaid = paymentRepository
                    .findByInvoiceId(invoice.getInvoiceId())
                    .stream()
                    .map(Payment::getAmountPaid)
                    .filter(amount -> amount != null)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal balance = invoice.getTotalAmount()
                    .subtract(totalPaid);

            if (balance.compareTo(BigDecimal.ZERO) > 0) {
                totalBalance = totalBalance.add(balance);
            }
        }

        return totalBalance;
    }


    public Map<String, Integer> getMostUsedDentalServices() {
        Map<String, Integer> serviceUsage = new LinkedHashMap<>();
        List<AppointmentService> appointmentServices =
                appointmentServiceRepository.findAll();
        for (AppointmentService appointmentService : appointmentServices) {
            int serviceId = appointmentService.getServiceId();
            if (appointmentService.getQuantity() <= 0) {
                continue;
            }
            dentalServiceRepository.findById(serviceId)
                    .ifPresent(dentalService -> {
                        String serviceName = dentalService.getServiceName();
                        serviceUsage.merge(
                                serviceName,
                                appointmentService.getQuantity(),
                                Integer::sum
                        );
                    });
        }

        return serviceUsage.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(
                        Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (first, second) -> first,
                        LinkedHashMap::new
                ));
    }

    private boolean isValidDateRange(
            LocalDate startDate, LocalDate endDate) {

        return startDate != null &&
                endDate != null &&
                !startDate.isAfter(endDate);
    }


    public BigDecimal getTotalInvoicedAmount() {
        return invoiceRepository.findAll()
                .stream()
                .map(Invoice::getTotalAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotalPaymentsReceived() {
        return paymentRepository.findAll()
                .stream()
                .map(Payment::getAmountPaid)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
