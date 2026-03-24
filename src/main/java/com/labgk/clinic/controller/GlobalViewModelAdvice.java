package com.labgk.clinic.controller;

import com.labgk.clinic.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalViewModelAdvice {

    private final DepartmentRepository departmentRepository;

    public GlobalViewModelAdvice(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @ModelAttribute("departments")
    public Object departments() {
        return departmentRepository.findAll();
    }
}
