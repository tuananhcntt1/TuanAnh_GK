package com.labgk.clinic.service;

import com.labgk.clinic.dto.RegisterRequest;
import com.labgk.clinic.entity.Patient;
import com.labgk.clinic.entity.Role;
import com.labgk.clinic.entity.RoleName;
import com.labgk.clinic.repository.PatientRepository;
import com.labgk.clinic.repository.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final PatientRepository patientRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(PatientRepository patientRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegisterRequest request) {
        if (patientRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username da ton tai");
        }
        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email da ton tai");
        }

        Role patientRole = roleRepository.findByName(RoleName.PATIENT)
                .orElseThrow(() -> new IllegalStateException("Role PATIENT chua duoc tao"));

        Patient patient = new Patient();
        patient.setUsername(request.getUsername());
        patient.setPassword(passwordEncoder.encode(request.getPassword()));
        patient.setEmail(request.getEmail());
        patient.getRoles().add(patientRole);

        patientRepository.save(patient);
    }
}
