package com.dentalclinic.service;

import com.dentalclinic.model.Dentist;
import java.util.List;
import java.util.Optional;

public interface DentistService {

    List<Dentist> getAllDentists();
    Optional<Dentist> getDentistById(int dentistId);
    Optional<Dentist> getDentistByUserId(int userId);
    boolean addDentist(Dentist dentist);
    boolean updateDentist(Dentist dentist);
    boolean deleteDentist(int dentistId);
}
