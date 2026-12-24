
package com.dentalclinic.service;

import com.dentalclinic.model.DentalService;
import com.dentalclinic.repository.DentalServiceRepository;

import java.util.List;
import java.util.Optional;

public class DentalServiceImpl implements DentalServiceStruct {

    private final DentalServiceRepository dentalServiceRepository;

    public DentalServiceImpl(
            DentalServiceRepository dentalServiceRepository) {
        this.dentalServiceRepository = dentalServiceRepository;
    }

    @Override
    public List<DentalService> getAllDentalServices() {
        return dentalServiceRepository.findAll();
    }

    @Override
    public Optional<DentalService> getDentalServiceById(int serviceId) {

        if (serviceId <= 0) {
            return Optional.empty();
        }

        return dentalServiceRepository.findById(serviceId);
    }

    @Override
    public List<DentalService> getDentalServicesByStatus(String status) {

        if (!isValidStatus(status)) {
            return List.of();
        }

        return dentalServiceRepository.findByStatus(status);
    }

    @Override
    public List<DentalService> searchDentalServicesByName(String name) {

        if (name == null || name.isBlank()) {
            return List.of();
        }

        Optional<DentalService> service =
                dentalServiceRepository.findByName(name.trim());

        return service.map(List::of).orElseGet(List::of);
    }

    @Override
    public boolean addDentalService(DentalService dentalService) {

        if (!isValidDentalService(dentalService)) {
            return false;
        }

        String serviceName = dentalService.getServiceName().trim();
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

    @Override
    public boolean updateDentalService(DentalService dentalService) {
        if (dentalService == null ||
                dentalService.getServiceId() <= 0 ||
                !isValidDentalService(dentalService)) {
            return false;
        }

        if (dentalServiceRepository.findById(
                dentalService.getServiceId()).isEmpty()) {
            return false;
        }

        String serviceName = dentalService.getServiceName().trim();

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

    private boolean isValidStatus(String status) {

        return "Available".equals(status) ||
                "Unavailable".equals(status);
    }
}
