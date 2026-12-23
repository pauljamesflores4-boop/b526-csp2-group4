
package com.dentalclinic.service;

import com.dentalclinic.model.DentalService;
import com.dentalclinic.repository.DentalServiceRepository;

import java.util.List;
import java.util.Optional;

public class DentalServiceImpl implements DentalServiceStruct {

    private final DentalServiceRepository dentalServiceRepository;

    // Constructor
    public DentalServiceImpl(
            DentalServiceRepository dentalServiceRepository) {
        this.dentalServiceRepository = dentalServiceRepository;
    }

    // 1. GET ALL DENTAL SERVICES
    @Override
    public List<DentalService> getAllDentalServices() {
        return dentalServiceRepository.findAll();
    }

    // 2. GET DENTAL SERVICE BY ID
    @Override
    public Optional<DentalService> getDentalServiceById(int serviceId) {

        if (serviceId <= 0) {
            return Optional.empty();
        }

        return dentalServiceRepository.findById(serviceId);
    }

    // 3. GET DENTAL SERVICES BY STATUS
    @Override
    public List<DentalService> getDentalServicesByStatus(String status) {

        if (!isValidStatus(status)) {
            return List.of();
        }

        return dentalServiceRepository.findByStatus(status);
    }

    // 4. SEARCH DENTAL SERVICES BY NAME
    @Override
    public List<DentalService> searchDentalServicesByName(String name) {

        if (name == null || name.isBlank()) {
            return List.of();
        }

        Optional<DentalService> service =
                dentalServiceRepository.findByName(name.trim());

        return service.map(List::of).orElseGet(List::of);
    }

    // 5. ADD DENTAL SERVICE
    @Override
    public boolean addDentalService(DentalService dentalService) {

        if (!isValidDentalService(dentalService)) {
            return false;
        }

        String serviceName = dentalService.getServiceName().trim();

        // Prevent duplicate service names
        if (dentalServiceRepository.findByName(serviceName).isPresent()) {
            return false;
        }

        dentalService.setServiceName(serviceName);
        dentalService.setDescription(
                dentalService.getDescription() == null
                        ? null
                        : dentalService.getDescription().trim()
        );

        return dentalServiceRepository.save(dentalService);
    }

    // 6. UPDATE DENTAL SERVICE
    @Override
    public boolean updateDentalService(DentalService dentalService) {

        if (dentalService == null ||
                dentalService.getServiceId() <= 0 ||
                !isValidDentalService(dentalService)) {
            return false;
        }

        // Check if service exists
        if (dentalServiceRepository.findById(
                dentalService.getServiceId()).isEmpty()) {
            return false;
        }

        String serviceName = dentalService.getServiceName().trim();

        // Prevent duplicate names, excluding the current service
        Optional<DentalService> existingService =
                dentalServiceRepository.findByName(serviceName);

        if (existingService.isPresent() &&
                existingService.get().getServiceId()
                        != dentalService.getServiceId()) {
            return false;
        }

        dentalService.setServiceName(serviceName);
        dentalService.setDescription(
                dentalService.getDescription() == null
                        ? null
                        : dentalService.getDescription().trim()
        );

        return dentalServiceRepository.update(dentalService);
    }

    // 7. DELETE DENTAL SERVICE
    @Override
    public boolean deleteDentalService(int serviceId) {

        if (serviceId <= 0) {
            return false;
        }

        if (dentalServiceRepository.findById(serviceId).isEmpty()) {
            return false;
        }

        return dentalServiceRepository.delete(serviceId);
    }

    // 8. VALIDATE DENTAL SERVICE
    private boolean isValidDentalService(DentalService dentalService) {

        if (dentalService == null) {
            return false;
        }

        if (dentalService.getServiceName() == null ||
                dentalService.getServiceName().isBlank() ||
                dentalService.getServiceName().trim().length() > 100) {
            return false;
        }

        if (dentalService.getServiceFee() == null ||
                dentalService.getServiceFee().signum() < 0) {
            return false;
        }

        return isValidStatus(dentalService.getStatus());
    }

    // 9. VALIDATE SERVICE STATUS
    private boolean isValidStatus(String status) {

        return "Available".equals(status) ||
                "Unavailable".equals(status);
    }
}
