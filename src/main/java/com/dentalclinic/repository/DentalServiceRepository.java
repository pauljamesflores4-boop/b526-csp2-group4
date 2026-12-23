
package com.dentalclinic.repository;

import com.dentalclinic.model.DentalService;

import java.util.List;
import java.util.Optional;

public interface DentalServiceRepository {

    List<DentalService> findAll();

    Optional<DentalService> findById(int serviceId);

    List<DentalService> findByStatus(String status);

    Optional<DentalService> findByName(String serviceName);

    boolean save(DentalService dentalService);

    boolean update(DentalService dentalService);

    boolean delete(int serviceId);
}
