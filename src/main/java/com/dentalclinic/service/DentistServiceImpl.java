package com.dentalclinic.service;

import com.dentalclinic.model.Dentist;
import com.dentalclinic.repository.DentistRepository;

import java.util.List;
import java.util.Optional;

public class DentistServiceImpl implements DentistService {

    private final DentistRepository dentistRepository;

    public DentistServiceImpl(DentistRepository dentistRepository) {
        this.dentistRepository = dentistRepository;
    }

    @Override
    public List<Dentist> getAllDentists() {
        return dentistRepository.findAll();
    }

    @Override
    public Optional<Dentist> getDentistById(int dentistId) {
        if (dentistId <= 0) {
            return Optional.empty();
        }

        return dentistRepository.findById(dentistId);
    }

    @Override
    public Optional<Dentist> getDentistByUserId(int userId) {
        if (userId <= 0) {
            return Optional.empty();
        }

        return dentistRepository.findByUserId(userId);
    }

    @Override
    public boolean addDentist(Dentist dentist) {
        if (!isValidDentist(dentist)) {
            return false;
        }

        if (dentistRepository.findByUserId(dentist.getUserId()).isPresent()) {
            return false;
        }

        return dentistRepository.save(dentist);
    }

    @Override
    public boolean updateDentist(Dentist dentist) {
        if (dentist == null ||
                dentist.getDentistId() <= 0 ||
                !isValidDentist(dentist)) {
            return false;
        }

        Optional<Dentist> existing =
                dentistRepository.findById(dentist.getDentistId());

        if (existing.isEmpty()) {
            return false;
        }

        Optional<Dentist> userDentist =
                dentistRepository.findByUserId(dentist.getUserId());

        if (userDentist.isPresent() &&
                userDentist.get().getDentistId() != dentist.getDentistId()) {
            return false;
        }

        return dentistRepository.update(dentist);
    }

    @Override
    public boolean deleteDentist(int dentistId) {
        if (dentistId <= 0 ||
                dentistRepository.findById(dentistId).isEmpty()) {
            return false;
        }

        return dentistRepository.delete(dentistId);
    }

    private boolean isValidDentist(Dentist dentist) {
        return dentist != null &&
                dentist.getUserId() > 0 &&
                dentist.getSpecialization() != null &&
                !dentist.getSpecialization().trim().isEmpty() &&
                dentist.getLicenseNumber() != null &&
                !dentist.getLicenseNumber().trim().isEmpty() &&
                dentist.getAvailability() != null &&
                !dentist.getAvailability().trim().isEmpty();
    }
}
