package com.dentalclinic.service;

import com.dentalclinic.model.AppointmentService;
import com.dentalclinic.model.DentalService;

import java.util.List;

public interface ServiceAssignmentService {

    List<DentalService> getAvailableDentalServices();

    List<AppointmentService> getServicesByAppointmentId(int appointmentId);

    boolean assignDentalService(
            int appointmentId,
            int serviceId,
            int quantity
    );
}