package com.example.survey.service;

import com.example.survey.entity.ERole;
import com.example.survey.entity.Role;

public interface RoleService {
    Role getOrSaveRole(ERole role);
}