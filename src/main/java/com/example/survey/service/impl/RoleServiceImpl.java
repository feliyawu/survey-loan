package com.example.survey.service.impl;

import com.example.survey.entity.ERole;
import com.example.survey.entity.Role;
import com.example.survey.repository.AppUserRepository;
import com.example.survey.repository.RoleRepository;
import com.example.survey.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;

    @Autowired
    public RoleServiceImpl(AppUserRepository appUserRepository, RoleRepository roleRepository) {
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
    }


    @Override
    public Role getOrSaveRole(ERole role) {
        return roleRepository.findByRoleName(role).orElseGet(
                () -> roleRepository.save(new Role(null, role))
        );
    }
}