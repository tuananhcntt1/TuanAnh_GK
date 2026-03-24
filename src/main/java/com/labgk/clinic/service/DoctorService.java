package com.labgk.clinic.service;

import com.labgk.clinic.dto.DoctorRequest;
import com.labgk.clinic.entity.Department;
import com.labgk.clinic.entity.Doctor;
import com.labgk.clinic.repository.DepartmentRepository;
import com.labgk.clinic.repository.DoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public DoctorService(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    public Page<Doctor> listDoctors(String q, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if (q == null || q.isBlank()) {
            return doctorRepository.findAll(pageable);
        }
        return doctorRepository.findByNameContainingIgnoreCase(q.trim(), pageable);
    }

    public Doctor findById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay bac si"));
    }

    @Transactional
    public Doctor create(DoctorRequest request) {
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay khoa"));

        Doctor doctor = new Doctor();
        doctor.setName(request.getName());
        doctor.setImage(request.getImage());
        doctor.setSpecialty(request.getSpecialty());
        doctor.setDepartment(department);

        return doctorRepository.save(doctor);
    }

    @Transactional
    public Doctor update(Long id, DoctorRequest request) {
        Doctor doctor = findById(id);
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay khoa"));

        doctor.setName(request.getName());
        doctor.setImage(request.getImage());
        doctor.setSpecialty(request.getSpecialty());
        doctor.setDepartment(department);

        return doctorRepository.save(doctor);
    }

    @Transactional
    public void delete(Long id) {
        doctorRepository.deleteById(id);
    }
}
