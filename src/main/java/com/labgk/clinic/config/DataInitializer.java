package com.labgk.clinic.config;

import com.labgk.clinic.entity.*;
import com.labgk.clinic.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(RoleRepository roleRepository,
                               PatientRepository patientRepository,
                               DepartmentRepository departmentRepository,
                               DoctorRepository doctorRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            Role adminRole = roleRepository.findByName(RoleName.ADMIN).orElseGet(() -> {
                Role role = new Role();
                role.setName(RoleName.ADMIN);
                return roleRepository.save(role);
            });

            Role patientRole = roleRepository.findByName(RoleName.PATIENT).orElseGet(() -> {
                Role role = new Role();
                role.setName(RoleName.PATIENT);
                return roleRepository.save(role);
            });

            if (!patientRepository.existsByUsername("admin")) {
                Patient admin = new Patient();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@clinic.local");
                admin.getRoles().add(adminRole);
                patientRepository.save(admin);
            }

            if (!patientRepository.existsByUsername("patient")) {
                Patient patient = new Patient();
                patient.setUsername("patient");
                patient.setPassword(passwordEncoder.encode("patient123"));
                patient.setEmail("patient@clinic.local");
                patient.getRoles().add(patientRole);
                patientRepository.save(patient);
            }

            if (departmentRepository.count() == 0) {
                Department internal = new Department();
                internal.setName("Noi Tong Hop");
                Department pediatric = new Department();
                pediatric.setName("Nhi");
                Department cardio = new Department();
                cardio.setName("Tim Mach");
                departmentRepository.saveAll(List.of(internal, pediatric, cardio));
            }

            if (doctorRepository.count() == 0) {
                List<Department> departments = departmentRepository.findAll();
                Doctor d1 = doctor("BS. Nguyen Van A", "https://images.unsplash.com/photo-1559839734-2b71ea197ec2", "Noi khoa", departments.get(0));
                Doctor d2 = doctor("BS. Tran Thi B", "https://images.unsplash.com/photo-1612349317150-e413f6a5b16d", "Nhi khoa", departments.get(1));
                Doctor d3 = doctor("BS. Le Van C", "https://images.unsplash.com/photo-1651008376811-b90baee60c1f", "Tim mach", departments.get(2));
                Doctor d4 = doctor("BS. Pham Thi D", "https://images.unsplash.com/photo-1537368910025-700350fe46c7", "Noi tiet", departments.get(0));
                Doctor d5 = doctor("BS. Hoang Van E", "https://images.unsplash.com/photo-1584515933487-779824d29309", "Nhi so sinh", departments.get(1));
                Doctor d6 = doctor("BS. Do Thi F", "https://images.unsplash.com/photo-1594824476967-48c8b964273f", "Huyet ap", departments.get(2));
                doctorRepository.saveAll(List.of(d1, d2, d3, d4, d5, d6));
            }
        };
    }

    private Doctor doctor(String name, String image, String specialty, Department department) {
        Doctor doctor = new Doctor();
        doctor.setName(name);
        doctor.setImage(image);
        doctor.setSpecialty(specialty);
        doctor.setDepartment(department);
        return doctor;
    }
}
