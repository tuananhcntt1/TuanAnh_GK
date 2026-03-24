package com.labgk.clinic.service;

import com.labgk.clinic.dto.AppointmentRequest;
import com.labgk.clinic.entity.Appointment;
import com.labgk.clinic.entity.Doctor;
import com.labgk.clinic.entity.Patient;
import com.labgk.clinic.repository.AppointmentRepository;
import com.labgk.clinic.repository.DoctorRepository;
import com.labgk.clinic.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public void book(String username, AppointmentRequest request) {
        Patient patient = patientRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay benh nhan"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay bac si"));

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());

        appointmentRepository.save(appointment);
    }

    public List<Appointment> myAppointments(String username) {
        Patient patient = patientRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay benh nhan"));
        return appointmentRepository.findByPatientOrderByAppointmentDateAsc(patient);
    }
}
