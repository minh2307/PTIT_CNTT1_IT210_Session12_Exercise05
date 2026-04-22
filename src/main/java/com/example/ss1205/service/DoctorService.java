package com.example.ss1205.service;

import com.example.ss1205.model.Doctor;
import java.util.List;
import java.util.Optional;

public interface DoctorService {
    
    List<Doctor> getAllDoctors();
    
    Optional<Doctor> getDoctorById(String maBacSi);
    
    Doctor createDoctor(Doctor doctor);
    
    Doctor updateDoctor(String maBacSi, Doctor doctor);
    
    void deleteDoctor(String maBacSi);
    
    List<Doctor> searchDoctorsByPhone(String phone);
    
    boolean existsByMaBacSi(String maBacSi);
    
    long getDoctorCount();
}
