package com.dentalclinic.controller;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.service.AppointmentService;
import com.dentalclinic.view.AppointmentView;

import java.util.List;
import java.util.Optional;

import com.dentalclinic.model.DentalService;
import com.dentalclinic.service.ServiceAssignmentService;


public class AppointmentController {
    private final AppointmentService appointmentService;
    private final AppointmentView appointmentView;
    private final ServiceAssignmentService serviceAssignmentService;

    public AppointmentController(
            AppointmentService appointmentService,
            AppointmentView appointmentView,
            ServiceAssignmentService serviceAssignmentService
    ) {
        this.appointmentService = appointmentService;
        this.appointmentView = appointmentView;
        this.serviceAssignmentService = serviceAssignmentService;
    }
    public void manageAppointments() {
        int choice;
        do {
            appointmentView.displayAppointmentMenu();
            choice = appointmentView.getMenuChoice();
            switch (choice) {
                case 1:
                    scheduleAppointment();
                    break;
                case 2:
                    viewAllAppointments();
                    break;
                case 3:
                    searchAppointment();
                    break;
                case 4:
                    updateAppointment();
                    break;
                case 5:
                    updateAppointmentStatus();
                    break;
                case 6:
                    cancelAppointment();
                    break;
                case 7:
                    deleteAppointment();
                    break;
                case 8:
                    assignDentalService();
                    break;
                case 0:
                    break;
                default:
                    appointmentView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }


        } while (choice != 0);
    }

    private void scheduleAppointment() {
        Appointment appointment =
                appointmentView.getAppointmentDetails();
        if (appointment == null) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment information."
            );
            return;
        }
        boolean success =
                appointmentService.scheduleAppointment(appointment);
        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment scheduled successfully!"
            );
        } else {
            appointmentView.displayErrorMessage(
                    "Failed to schedule appointment. Check patient, dentist, date, and availability."
            );
        }
    }

    private void viewAllAppointments() {
        List<Appointment> appointments =
                appointmentService.getAllAppointments();
        appointmentView.displayAllAppointments(appointments);
    }

    private void searchAppointment() {
        int appointmentId =
                appointmentView.getAppointmentId();
        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        Optional<Appointment> appointment =
                appointmentService.getAppointmentById(appointmentId);
        appointmentView.displayAppointment(
                appointment.orElse(null)
        );
    }

    private void updateAppointment() {
        int appointmentId =
                appointmentView.getAppointmentId();
        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        Optional<Appointment> existingAppointment =
                appointmentService.getAppointmentById(appointmentId);
        if (existingAppointment.isEmpty()) {
            appointmentView.displayErrorMessage(
                    "Appointment not found."
            );
            return;
        }

        Appointment updatedAppointment =
                appointmentView.getAppointmentDetails();
        if (updatedAppointment == null) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment information."
            );
            return;
        }

        updatedAppointment.setAppointmentId(appointmentId);
        boolean success =
                appointmentService.updateAppointment(updatedAppointment);
        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment updated successfully!"
            );
        } else {
            appointmentView.displayErrorMessage(
                    "Failed to update appointment. Check the details and availability."
            );
        }
    }

    private void updateAppointmentStatus() {
        int appointmentId =
                appointmentView.getAppointmentId();


        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        Optional<Appointment> existingAppointment =
                appointmentService.getAppointmentById(appointmentId);
        if (existingAppointment.isEmpty()) {
            appointmentView.displayErrorMessage("Appointment not found.");
            return;
        }

        String status = appointmentView.getAppointmentStatus();
        if (status == null) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment status."
            );
            return;
        }

        boolean success =
                appointmentService.updateAppointmentStatus(
                        appointmentId, status
                );

        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment status updated successfully!"
            );
        } else {
            appointmentView.displayErrorMessage(
                    "Failed to update appointment status."
            );
        }
    }

    private void cancelAppointment() {
        int appointmentId =
                appointmentView.getAppointmentId();
        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        boolean success =
                appointmentService.cancelAppointment(appointmentId);
        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment cancelled successfully!"
            );
        } else {
            appointmentView.displayErrorMessage(
                    "Failed to cancel appointment. It may not exist or may already be completed."
            );
        }
    }


    private void deleteAppointment() {
        int appointmentId =
                appointmentView.getAppointmentId();
        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        boolean success =
                appointmentService.deleteAppointment(appointmentId);
        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment deleted successfully!"
            );
        } else {
            appointmentView.displayErrorMessage(
                    "Failed to delete appointment."
            );
        }
    }

    private void assignDentalService() {

        int appointmentId = appointmentView.getAppointmentId();

        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        Optional<Appointment> appointment =
                appointmentService.getAppointmentById(appointmentId);

        if (appointment.isEmpty()) {
            appointmentView.displayErrorMessage(
                    "Appointment not found."
            );
            return;
        }

        List<DentalService> availableServices =
                serviceAssignmentService.getAvailableDentalServices();

        if (availableServices == null || availableServices.isEmpty()) {
            appointmentView.displayErrorMessage(
                    "No available dental services found."
            );
            return;
        }

        appointmentView.displayAvailableDentalServices(availableServices);

        int serviceId = appointmentView.getDentalServiceId();

        if (serviceId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid dental service ID."
            );
            return;
        }

        DentalService selectedService = null;

        for (DentalService service : availableServices) {
            if (service.getServiceId() == serviceId) {
                selectedService = service;
                break;
            }
        }

        if (selectedService == null) {
            appointmentView.displayErrorMessage(
                    "Dental service not found or unavailable."
            );
            return;
        }

        int quantity = appointmentView.getServiceQuantity();

        if (quantity <= 0) {
            appointmentView.displayErrorMessage(
                    "Quantity must be greater than zero."
            );
            return;
        }

        boolean success =
                serviceAssignmentService.assignDentalService(
                        appointmentId,
                        serviceId,
                        quantity
                );

        if (success) {
            appointmentView.displaySuccessMessage(
                    "Dental service assigned successfully!"
            );

            appointmentView.displayAssignedService(
                    selectedService.getServiceName(),
                    quantity,
                    selectedService.getServiceFee()
            );

        } else {
            appointmentView.displayErrorMessage(
                    "Failed to assign dental service. Check the appointment and service details."
            );
        }
    }

    public void viewDentistAppointments(int dentistId) {

        if (dentistId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid dentist ID."
            );
            return;
        }

        List<Appointment> appointments =
                appointmentService.getAppointmentsByDentistId(dentistId);

        appointmentView.displayAllAppointments(appointments);
    }

    public void updateDentistAppointmentStatus(int dentistId) {

        if (dentistId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid dentist ID."
            );
            return;
        }

        List<Appointment> appointments =
                appointmentService.getAppointmentsByDentistId(dentistId);

        appointmentView.displayAllAppointments(appointments);

        int appointmentId = appointmentView.getAppointmentId();

        if (appointmentId <= 0) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment ID."
            );
            return;
        }

        Optional<Appointment> appointmentOptional =
                appointmentService.getAppointmentById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            appointmentView.displayErrorMessage(
                    "Appointment not found."
            );
            return;
        }

        Appointment appointment = appointmentOptional.get();

        if (appointment.getDentistId() != dentistId) {
            appointmentView.displayErrorMessage(
                    "You are not authorized to update this appointment."
            );
            return;
        }

        String status = appointmentView.getAppointmentStatus();

        if (status == null) {
            appointmentView.displayErrorMessage(
                    "Invalid appointment status."
            );
            return;
        }

        boolean success =
                appointmentService.updateDentistAppointmentStatus(
                        appointmentId,
                        dentistId,
                        status
                );

        if (success) {
            appointmentView.displaySuccessMessage(
                    "Appointment status updated successfully!");

            List<Appointment> updatedAppointments =
                    appointmentService.getAppointmentsByDentistId(dentistId);

            appointmentView.displayAllAppointments(updatedAppointments);

        } else {
            appointmentView.displayErrorMessage(
                    "Failed to update appointment status."
            );
        }
    }

}
