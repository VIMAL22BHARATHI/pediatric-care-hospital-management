package com.examly.springapp.service;

public interface PatientService {
    com.examly.springapp.model.Patient addPatient(com.examly.springapp.model.Patient patient);
    com.examly.springapp.model.Patient getPatientById(Long id);
    com.examly.springapp.model.Patient updatePatient(Long id, com.examly.springapp.model.Patient patient);
}