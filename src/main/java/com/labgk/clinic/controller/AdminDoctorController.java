package com.labgk.clinic.controller;

import com.labgk.clinic.dto.DoctorRequest;
import com.labgk.clinic.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/doctors")
public class AdminDoctorController {

    private final DoctorService doctorService;

    public AdminDoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "") String q,
                       Model model) {
        model.addAttribute("doctorPage", doctorService.listDoctors(q, page, 5));
        model.addAttribute("query", q);
        return "admin/doctor-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("doctorRequest", new DoctorRequest());
        return "admin/doctor-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("doctorRequest") DoctorRequest request,
                         BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/doctor-form";
        }
        doctorService.create(request);
        return "redirect:/admin/doctors";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var doctor = doctorService.findById(id);
        DoctorRequest request = new DoctorRequest();
        request.setName(doctor.getName());
        request.setImage(doctor.getImage());
        request.setSpecialty(doctor.getSpecialty());
        request.setDepartmentId(doctor.getDepartment().getId());
        model.addAttribute("doctorId", id);
        model.addAttribute("doctorRequest", request);
        return "admin/doctor-edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("doctorRequest") DoctorRequest request,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("doctorId", id);
            return "admin/doctor-edit";
        }
        doctorService.update(id, request);
        return "redirect:/admin/doctors";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        doctorService.delete(id);
        return "redirect:/admin/doctors";
    }
}
