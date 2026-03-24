package com.labgk.clinic.repository;

import com.labgk.clinic.entity.Role;
import com.labgk.clinic.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
