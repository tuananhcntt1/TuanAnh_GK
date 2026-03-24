package com.labgk.clinic.controller;

import com.labgk.clinic.dto.AppointmentRequest;
import com.labgk.clinic.entity.Doctor;
import com.labgk.clinic.service.AppointmentService;
import com.labgk.clinic.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final DoctorService doctorService;

    public AppointmentController(AppointmentService appointmentService, DoctorService doctorService) {
        this.appointmentService = appointmentService;
        this.doctorService = doctorService;
    }

    @GetMapping("/enroll/{doctorId}")
    public String enrollForm(@PathVariable Long doctorId, Model model) {
        Doctor doctor = doctorService.findById(doctorId);
        AppointmentRequest request = new AppointmentRequest();
        request.setDoctorId(doctor.getId());
        request.setDoctorName(doctor.getName());
        model.addAttribute("appointmentRequest", request);
        return "appointment/book";
    }

    @PostMapping("/enroll")
    public String enroll(@Valid @ModelAttribute("appointmentRequest") AppointmentRequest request,
                         BindingResult bindingResult,
                         @AuthenticationPrincipal UserDetails userDetails,
                         Model model) {
        if (bindingResult.hasErrors()) {
            return "appointment/book";
        }

        try {
            appointmentService.book(userDetails.getUsername(), request);
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "appointment/book";
        }

        return "redirect:/appointments/my?booked";
    }

    @GetMapping("/appointments/my")
    public String myAppointments(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("appointments", appointmentService.myAppointments(userDetails.getUsername()));
        return "appointment/my-appointments";
    }
}
