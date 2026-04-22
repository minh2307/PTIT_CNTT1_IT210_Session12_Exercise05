package com.example.ss1205.repository;

import com.example.ss1205.model.Doctor;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DoctorRepository {
    
    private final List<Doctor> doctors = new ArrayList<>();
    
    public DoctorRepository() {
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        doctors.add(new Doctor("BS001", "Nguyãn Vãn A", "Nôi", 5, "0912345678", 
                            "Hà Nôi", LocalDate.of(2019, 1, 15), "/images/doctor1.jpg"));
        doctors.add(new Doctor("BS002", "Tran Thi B", "Tim mach", 10, "0923456789", 
                            "TP HCM", LocalDate.of(2014, 6, 20), "/images/doctor1.jpg"));
        doctors.add(new Doctor("BS003", "Lê Vãn C", "Ngoãi", 8, "0934567890", 
                            "à Nang", LocalDate.of(2016, 3, 10), "/images/doctor1.jpg"));
    }
    
    public List<Doctor> findAll() {
        return new ArrayList<>(doctors);
    }
    
    public Optional<Doctor> findById(String maBacSi) {
        return doctors.stream()
            .filter(d -> d.getMaBacSi().equals(maBacSi))
            .findFirst();
    }
    
    public Optional<Doctor> findByPhone(String phone) {
        return doctors.stream()
            .filter(d -> d.getSoDienThoai().contains(phone))
            .findFirst();
    }
    
    public List<Doctor> findByPhoneContaining(String phone) {
        return doctors.stream()
            .filter(d -> d.getSoDienThoai().contains(phone))
            .collect(Collectors.toList());
    }
    
    public boolean existsById(String maBacSi) {
        return doctors.stream()
            .anyMatch(d -> d.getMaBacSi().equals(maBacSi));
    }
    
    public Doctor save(Doctor doctor) {
        if (existsById(doctor.getMaBacSi())) {
            for (int i = 0; i < doctors.size(); i++) {
                if (doctors.get(i).getMaBacSi().equals(doctor.getMaBacSi())) {
                    doctors.set(i, doctor);
                    break;
                }
            }
        } else {
            doctors.add(doctor);
        }
        return doctor;
    }
    
    public void deleteById(String maBacSi) {
        doctors.removeIf(d -> d.getMaBacSi().equals(maBacSi));
    }
    
    public long count() {
        return doctors.size();
    }
    
    public void clear() {
        doctors.clear();
    }
}
