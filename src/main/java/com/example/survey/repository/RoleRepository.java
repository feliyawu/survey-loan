package com.example.survey.repository;

import com.example.survey.entity.ERole;
import com.example.survey.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
    Optional<Role> findByRoleName(ERole roleName);
}
