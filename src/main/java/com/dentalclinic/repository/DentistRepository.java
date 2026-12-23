
package com.dentalclinic.repository;

import com.dentalclinic.model.Dentist;

import java.util.List;
import java.util.Optional;

public interface DentistRepository {

    List<Dentist> findAll();

    Optional<Dentist> findById(int dentistId);

    Optional<Dentist> findByUserId(int userId);

    boolean save(Dentist dentist);

    boolean update(Dentist dentist);

    boolean delete(int dentistId);
}
