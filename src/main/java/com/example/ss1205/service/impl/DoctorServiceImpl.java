package com.example.ss1205.service.impl;

import com.example.ss1205.model.Doctor;
import com.example.ss1205.repository.DoctorRepository;
import com.example.ss1205.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {
    
    private final DoctorRepository doctorRepository;
    
    @Autowired
    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
    
    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    
    @Override
    public Optional<Doctor> getDoctorById(String maBacSi) {
        return doctorRepository.findById(maBacSi);
    }
    
    @Override
    public Doctor createDoctor(Doctor doctor) {
        if (doctorRepository.existsById(doctor.getMaBacSi())) {
            throw new IllegalArgumentException("Mã bác sinh này dã tôn tai");
        }
        return doctorRepository.save(doctor);
    }
    
    @Override
    public Doctor updateDoctor(String maBacSi, Doctor doctor) {
        if (!doctorRepository.existsById(maBacSi)) {
            throw new IllegalArgumentException("Không tìm thây bác sinh vôi mã: " + maBacSi);
        }
        doctor.setMaBacSi(maBacSi);
        return doctorRepository.save(doctor);
    }
    
    @Override
    public void deleteDoctor(String maBacSi) {
        if (!doctorRepository.existsById(maBacSi)) {
            throw new IllegalArgumentException("Không tìm thây bác sinh vôi mã: " + maBacSi);
        }
        doctorRepository.deleteById(maBacSi);
    }
    
    @Override
    public List<Doctor> searchDoctorsByPhone(String phone) {
        return doctorRepository.findByPhoneContaining(phone);
    }
    
    @Override
    public boolean existsByMaBacSi(String maBacSi) {
        return doctorRepository.existsById(maBacSi);
    }
    
    @Override
    public long getDoctorCount() {
        return doctorRepository.count();
    }
}
