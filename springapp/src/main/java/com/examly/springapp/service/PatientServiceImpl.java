package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.PatientRepository;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {
    
    private final PatientRepository patientRepository;
    
    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public Patient getPatientById(Long id) {
        Optional<Patient> patient = patientRepository.findById(id);
        return patient.orElse(null);
    }

    @Override
    public Patient updatePatient(Long id, Patient patient) {
        patient.setId(id);
        return patientRepository.save(patient);
    }
}