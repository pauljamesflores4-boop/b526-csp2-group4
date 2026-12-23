
package com.dentalclinic.service;

import com.dentalclinic.model.DentalService;

import java.util.List;
import java.util.Optional;

public interface DentalServiceStruct {

    // Retrieve all dental services
    List<DentalService> getAllDentalServices();

    // Find dental service by ID
    Optional<DentalService> getDentalServiceById(int serviceId);

    // Retrieve services by status
    List<DentalService> getDentalServicesByStatus(String status);

    // Search dental services by name
    List<DentalService> searchDentalServicesByName(String name);

    // Add a new dental service
    boolean addDentalService(DentalService dentalService);

    // Update existing dental service
    boolean updateDentalService(DentalService dentalService);

    // Delete dental service
    boolean deleteDentalService(int serviceId);
}
