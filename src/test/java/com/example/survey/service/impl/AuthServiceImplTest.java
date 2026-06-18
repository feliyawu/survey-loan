package com.example.survey.service.impl;

import com.example.survey.dto.LoginDTO;
import com.example.survey.dto.UserDTO;
import com.example.survey.entity.AppUser;
import com.example.survey.entity.ERole;
import com.example.survey.entity.Role;
import com.example.survey.entity.UserDetailsImpl;
import com.example.survey.repository.AppUserRepository;
import com.example.survey.security.JwtUtils;
import com.example.survey.service.RoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.example.survey.entity.ERole.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;
    @MockBean
    private AuthenticationManager authenticationManager;
    @MockBean
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtUtils jwtUtils;
    @InjectMocks
    private AuthServiceImpl authService;
    @MockBean
    private RoleService roleService;
    private AppUser appUser;
    private UserDTO userDTO;
    @MockBean
    private Authentication authentication;

    @BeforeEach
    void setUp() {
        List<Role> roles = new ArrayList<Role>();
        roles.add(new Role("1", ROLE_CUSTOMER));
        appUser = new AppUser();
        appUser.setUserId("1234");
        appUser.setNik("12345");
        appUser.setPassword("12345");
        appUser.setRoles(roles);
        userDTO = new UserDTO(appUser);
        authService = new AuthServiceImpl(appUserRepository, authenticationManager, passwordEncoder, jwtUtils, roleService);
    }

    @Test
    void itShouldRegisterCustomerAndReturnUserDTO() {
        Role role = new Role("1", ROLE_CUSTOMER);
        when(roleService.getOrSaveRole(ROLE_CUSTOMER)).thenReturn(role);
        when(appUserRepository.save(any())).thenReturn(appUser);
        UserDTO actualDTO = authService.registerCustomer(appUser);
        verify(appUserRepository, times(1)).save(any());
        assertEquals(appUser.getNik(), actualDTO.getNik());
    }

    @Test
    void itShouldRegisterStaffAndReturnUserDTO() {
        Role role = new Role("1", ROLE_STAFF);
        when(roleService.getOrSaveRole(ROLE_STAFF)).thenReturn(role);
        when(appUserRepository.save(any())).thenReturn(appUser);
        UserDTO actualDTO = authService.registerStaff(appUser);
        verify(appUserRepository, times(1)).save(any());
        assertEquals(appUser.getNik(), actualDTO.getNik());
    }

    @Test
    void itShouldRegisterSupervisorAndReturnUserDTO() {
        Role role = new Role("1", ROLE_SUPERVISOR);
        when(roleService.getOrSaveRole(ROLE_SUPERVISOR)).thenReturn(role);
        when(appUserRepository.save(any())).thenReturn(appUser);
        UserDTO actualDTO = authService.registerSupervisor(appUser);
        verify(appUserRepository, times(1)).save(any());
        assertEquals(appUser.getNik(), actualDTO.getNik());
    }

    @Test
    void itShouldRegisterManagerAndReturnUserDTO() {
        Role role = new Role("1", ROLE_MANAGER);
        when(roleService.getOrSaveRole(ROLE_MANAGER)).thenReturn(role);
        when(appUserRepository.save(any())).thenReturn(appUser);
        UserDTO actualDTO = authService.registerManager(appUser);
        verify(appUserRepository, times(1)).save(any());
        assertEquals(appUser.getNik(), actualDTO.getNik());
    }

    @Test
    void itShouldLoginAndReturnLoginDTO() {
        when(authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(appUser.getNik(), appUser.getPassword())))
                .thenReturn(authentication);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetailsImpl userDetail = new UserDetailsImpl(appUser);
        when(authentication.getPrincipal()).thenReturn(userDetail);
        when(jwtUtils.generateTokenFromUsername(userDetail.getUsername())).thenReturn("token");
        LoginDTO loginDTO = authService.login(appUser);
        assertEquals("token", loginDTO.getToken());
    }

    @Test
    void itShouldReadUserByNikAndReturnUserDTO() {
        when(appUserRepository.findByNik(appUser.getNik())).thenReturn(any());
        when(appUserRepository.findByNik(appUser.getNik())).thenReturn(Optional.of(appUser));
        userDTO = authService.readUserByNik(appUser.getNik());
        assertEquals(appUser.getNik(), userDTO.getNik());
    }

    @Test
    void itShouldReadUserByUserIdAndRetunUserDTO() {
        when(appUserRepository.findByUserId(appUser.getUserId())).thenReturn(any());
        when(appUserRepository.findByUserId(appUser.getUserId())).thenReturn(Optional.of(appUser));
        userDTO = authService.readUserByUserId(appUser.getUserId());
        assertEquals(appUser.getNik(), userDTO.getNik());
    }

    @Test
    void itShouldGetByTokenAndReturnUserDTO() {
        when(authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(appUser.getNik(), appUser.getPassword())))
                .thenReturn(authentication);
        UserDetailsImpl userDetail = new UserDetailsImpl(appUser);
        when(authentication.getPrincipal()).thenReturn(userDetail);
        userDTO = authService.getByToken(authentication);
        assertEquals(userDetail.getNik(), userDTO.getNik());
    }
}