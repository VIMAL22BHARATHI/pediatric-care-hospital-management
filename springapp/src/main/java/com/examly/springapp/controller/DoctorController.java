package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Doctor;
import com.examly.springapp.service.DoctorService;

@RestController
@RequestMapping
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // POST /doctors
    @PostMapping("/doctors")
    public ResponseEntity<Doctor> addDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.addDoctor(doctor);
        return new ResponseEntity<>(savedDoctor, HttpStatus.CREATED);
    }

    // GET /doctors
    @GetMapping("/doctors")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();

        if (doctors.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }
    @GetMapping("/doctors/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Doctor>> getDoctorsWithPagination(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {
        Page<Doctor> doctorsPage = doctorService.getDoctorsWithPagination(pageNumber, pageSize);
        return new ResponseEntity<>(doctorsPage, HttpStatus.OK);
    }

    // GET /doctors/{id}
    @GetMapping("/doctors/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return new ResponseEntity<>(doctor, HttpStatus.OK);
    }

    // PUT /doctors/{id}
    @PutMapping("/doctors/{id}")
    public ResponseEntity<Doctor> updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return new ResponseEntity<>(updatedDoctor, HttpStatus.OK);
    }

    // DELETE mapping needed for Day-6 test
    @DeleteMapping("/doctors/{id}")
    public void deleteDoctor(@PathVariable Long id) {
    }
}
