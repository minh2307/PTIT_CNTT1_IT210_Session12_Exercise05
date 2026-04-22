package com.example.ss1205.controller;

import com.example.ss1205.model.Doctor;
import com.example.ss1205.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    
    @Value("${server.port}")
    private String serverPort;
    
    @Value("${server.servlet.context-path}")
    private String contextPath;
    
    private final DoctorService doctorService;
    
    @Autowired
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }
    
    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("contextPath", contextPath);
        return "doctors/list";
    }
    
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        model.addAttribute("action", "add");
        return "doctors/form";
    }
    
    @PostMapping("/add")
    public String addDoctor(@Valid @ModelAttribute("doctor") Doctor doctor, 
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("action", "add");
            return "doctors/form";
        }
        
        try {
            doctorService.createDoctor(doctor);
        } catch (IllegalArgumentException e) {
            result.rejectValue("maBacSi", "duplicate", e.getMessage());
            model.addAttribute("action", "add");
            return "doctors/form";
        }
        
        return "redirect:/doctors";
    }
    
    @GetMapping("/edit/{maBacSi}")
    public String showEditForm(@PathVariable String maBacSi, Model model) {
        Optional<Doctor> doctor = doctorService.getDoctorById(maBacSi);
        
        if (doctor.isPresent()) {
            model.addAttribute("doctor", doctor.get());
            model.addAttribute("action", "edit");
            return "doctors/form";
        }
        
        return "redirect:/doctors";
    }
    
    @PostMapping("/edit/{maBacSi}")
    public String updateDoctor(@PathVariable String maBacSi, 
                              @Valid @ModelAttribute("doctor") Doctor doctor,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("action", "edit");
            return "doctors/form";
        }
        
        try {
            doctorService.updateDoctor(maBacSi, doctor);
        } catch (IllegalArgumentException e) {
            result.rejectValue("maBacSi", "notfound", e.getMessage());
            model.addAttribute("action", "edit");
            return "doctors/form";
        }
        
        return "redirect:/doctors";
    }
    
    @GetMapping("/delete/{maBacSi}")
    public String deleteDoctor(@PathVariable String maBacSi) {
        try {
            doctorService.deleteDoctor(maBacSi);
        } catch (IllegalArgumentException e) {
            // Log error or handle as needed
        }
        
        return "redirect:/doctors";
    }
    
    @GetMapping("/search")
    public String searchDoctors(@RequestParam("phone") String phone, Model model) {
        List<Doctor> searchResults = doctorService.searchDoctorsByPhone(phone);
        
        model.addAttribute("doctors", searchResults);
        model.addAttribute("searchPhone", phone);
        model.addAttribute("serverPort", serverPort);
        model.addAttribute("contextPath", contextPath);
        return "doctors/list";
    }
}
