
package com.dentalclinic.repository;

import com.dentalclinic.model.AppointmentService;

import java.util.List;
import java.util.Optional;

public interface AppointmentServiceRepository {

    List<AppointmentService> findAll();

    Optional<AppointmentService> findById(int appointmentServiceId);

    List<AppointmentService> findByAppointmentId(int appointmentId);

    List<AppointmentService> findByServiceId(int serviceId);

    boolean save(AppointmentService appointmentService);

    boolean update(AppointmentService appointmentService);

    boolean delete(int appointmentServiceId);
}
