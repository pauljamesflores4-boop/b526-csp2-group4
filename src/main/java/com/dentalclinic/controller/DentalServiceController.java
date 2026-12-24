package com.dentalclinic.controller;

import com.dentalclinic.model.DentalService;
import com.dentalclinic.service.DentalServiceStruct;
import com.dentalclinic.view.DentalServiceView;

import java.util.List;
import java.util.Optional;

public class DentalServiceController {
    private final DentalServiceStruct dentalServiceService;
    private final DentalServiceView dentalServiceView;


    public DentalServiceController(
            DentalServiceStruct dentalServiceService,
            DentalServiceView dentalServiceView) {


        this.dentalServiceService = dentalServiceService;
        this.dentalServiceView = dentalServiceView;
    }


    public void manageDentalServices() {
        int choice;
        do {
            dentalServiceView.displayDentalServiceMenu();
            choice = dentalServiceView.getMenuChoice();

            switch (choice) {
                case 1:
                    addDentalService();
                    break;
                case 2:
                    viewAllDentalServices();
                    break;
                case 3:
                    searchDentalService();
                    break;
                case 4:
                    updateDentalService();
                    break;
                case 5:
                    deleteDentalService();
                    break;
                case 0:
                    break;
                default:
                    dentalServiceView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }
        } while (choice != 0);
    }
    private void addDentalService() {
        DentalService service =
                dentalServiceView.getDentalServiceDetails();
        if (service == null) {
            dentalServiceView.displayErrorMessage(
                    "Invalid dental service information."
            );
            return;
        }
        boolean success =
                dentalServiceService.addDentalService(service);
        if (success) {
            dentalServiceView.displaySuccessMessage(
                    "Dental service added successfully!"
            );
        } else {
            dentalServiceView.displayErrorMessage(
                    "Failed to add dental service. Check the information or duplicate service name."
            );
        }
    }

    private void viewAllDentalServices() {
        List<DentalService> services =
                dentalServiceService.getAllDentalServices();


        dentalServiceView.displayAllDentalServices(services);
    }

    private void searchDentalService() {
        int serviceId = dentalServiceView.getServiceId();


        if (serviceId <= 0) {
            dentalServiceView.displayErrorMessage(
                    "Invalid dental service ID."
            );
            return;
        }

        Optional<DentalService> service =
                dentalServiceService.getDentalServiceById(serviceId);
        dentalServiceView.displayDentalService(service.orElse(null));
    }

    private void updateDentalService() {
        int serviceId = dentalServiceView.getServiceId();

        if (serviceId <= 0) {
            dentalServiceView.displayErrorMessage(
                    "Invalid dental service ID."
            );
            return;
        }

        Optional<DentalService> existingService =
                dentalServiceService.getDentalServiceById(serviceId);

        if (existingService.isEmpty()) {
            dentalServiceView.displayErrorMessage(
                    "Dental service not found."
            );
            return;
        }

        DentalService updatedService =
                dentalServiceView.getDentalServiceDetails();

        if (updatedService == null) {
            dentalServiceView.displayErrorMessage(
                    "Invalid dental service information."
            );
            return;
        }

        updatedService.setServiceId(serviceId);
        boolean success = dentalServiceService.updateDentalService(updatedService);


        if (success) {dentalServiceView.displaySuccessMessage(
                    "Dental service updated successfully!");
        } else {
            dentalServiceView.displayErrorMessage(
                    "Failed to update dental service. Check the information or duplicate service name."
            );
        }
    }

    private void deleteDentalService() {
        int serviceId = dentalServiceView.getServiceId();
        if (serviceId <= 0) {
            dentalServiceView.displayErrorMessage(
                    "Invalid dental service ID."
            );
            return;
        }

        Optional<DentalService> existingService =
                dentalServiceService.getDentalServiceById(serviceId);

        if (existingService.isEmpty()) {
            dentalServiceView.displayErrorMessage(
                    "Dental service not found."
            );
            return;
        }

        boolean success =
                dentalServiceService.deleteDentalService(serviceId);

        if (success) {
            dentalServiceView.displaySuccessMessage(
                    "Dental service deleted successfully!"
            );
        } else {
            dentalServiceView.displayErrorMessage(
                    "Failed to delete dental service."
            );
        }
    }
}
