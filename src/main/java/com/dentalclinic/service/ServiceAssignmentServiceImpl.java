package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.model.AppointmentService;
import com.dentalclinic.model.DentalService;

import com.dentalclinic.repository.AppointmentRepository;
import com.dentalclinic.repository.AppointmentServiceRepository;
import com.dentalclinic.repository.DentalServiceRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ServiceAssignmentServiceImpl
        implements ServiceAssignmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentServiceRepository appointmentServiceRepository;
    private final DentalServiceRepository dentalServiceRepository;

    public ServiceAssignmentServiceImpl(
            AppointmentRepository appointmentRepository,
            AppointmentServiceRepository appointmentServiceRepository,
            DentalServiceRepository dentalServiceRepository
    ) {
        this.appointmentRepository = appointmentRepository;
        this.appointmentServiceRepository = appointmentServiceRepository;
        this.dentalServiceRepository = dentalServiceRepository;
    }

    @Override
    public List<DentalService> getAvailableDentalServices() {
        return dentalServiceRepository.findByStatus("Available");
    }

    @Override
    public List<AppointmentService> getServicesByAppointmentId(
            int appointmentId
    ) {
        return appointmentServiceRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public boolean assignDentalService(
            int appointmentId,
            int serviceId,
            int quantity
    ) {

        if (appointmentId <= 0 || serviceId <= 0 || quantity <= 0) {
            return false;
        }

        Optional<Appointment> appointmentOptional =
                appointmentRepository.findById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            return false;
        }

        Appointment appointment = appointmentOptional.get();

        if ("Cancelled".equalsIgnoreCase(
                appointment.getAppointmentStatus())) {
            return false;
        }

        Optional<DentalService> serviceOptional =
                dentalServiceRepository.findById(serviceId);

        if (serviceOptional.isEmpty()) {
            return false;
        }

        DentalService dentalService = serviceOptional.get();

        if (!"Available".equalsIgnoreCase(dentalService.getStatus())) {
            return false;
        }

        BigDecimal serviceFee = dentalService.getServiceFee();

        if (serviceFee == null || serviceFee.compareTo(BigDecimal.ZERO) < 0) {
            return false;
        }

        AppointmentService assignment = new AppointmentService();

        assignment.setAppointmentId(appointmentId);
        assignment.setServiceId(serviceId);
        assignment.setQuantity(quantity);
        assignment.setServicePrice(serviceFee);

        return appointmentServiceRepository.save(assignment);
    }
}