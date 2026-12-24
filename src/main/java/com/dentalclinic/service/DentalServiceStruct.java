
package com.dentalclinic.service;

import com.dentalclinic.model.DentalService;

import java.util.List;
import java.util.Optional;

public interface DentalServiceStruct {
    List<DentalService> getAllDentalServices();
    Optional<DentalService> getDentalServiceById(int serviceId);
    List<DentalService> getDentalServicesByStatus(String status);
    List<DentalService> searchDentalServicesByName(String name);
    boolean addDentalService(DentalService dentalService);
    boolean updateDentalService(DentalService dentalService);
    boolean deleteDentalService(int serviceId);
}
