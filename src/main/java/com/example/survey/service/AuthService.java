package com.example.survey.service;

import com.example.survey.dto.LoginDTO;
import com.example.survey.dto.UserDTO;
import com.example.survey.entity.AppUser;
import org.springframework.security.core.Authentication;

public interface AuthService {
    UserDTO registerCustomer(AppUser user);
    UserDTO registerStaff(AppUser user);
    UserDTO registerSupervisor(AppUser user);
    UserDTO registerManager(AppUser user);
    LoginDTO login(AppUser user);
    UserDTO readUserByNik(String nik);
    UserDTO readUserByUserId(String userId);
    UserDTO getByToken(Authentication authentication);
    AppUser getAppUserByToken(Authentication authentication);

}