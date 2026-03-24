package com.labgk.clinic.repository;

import com.labgk.clinic.entity.Appointment;
import com.labgk.clinic.entity.Patient;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @EntityGraph(attributePaths = {"doctor", "doctor.department"})
    List<Appointment> findByPatientOrderByAppointmentDateAsc(Patient patient);
}
