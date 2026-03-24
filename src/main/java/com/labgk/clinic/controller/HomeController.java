package com.labgk.clinic.controller;

import com.labgk.clinic.service.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.labgk.clinic.entity.Doctor;

@Controller
public class HomeController {

    private final DoctorService doctorService;

    public HomeController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping({"/", "/home"})
    public String home(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "") String q,
                       Model model) {
        Page<Doctor> doctorPage = doctorService.listDoctors(q, page, 5);
        model.addAttribute("doctorPage", doctorPage);
        model.addAttribute("query", q);
        return "home";
    }

    @GetMapping("/courses")
    public String courses() {
        return "courses";
    }
}
