package com.example.survey.controller;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.dto.CustomerDTO;
import com.example.survey.dto.LoginDTO;
import com.example.survey.dto.UserDTO;
import com.example.survey.entity.*;
import com.example.survey.service.AuthService;
import com.example.survey.service.CustomerService;
import com.example.survey.utils.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.catalina.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @MockBean
    private AuthService authService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MockMvc mockMvc;
    @Captor
    private ArgumentCaptor<AppUser> appUserArgumentCaptor;
    private AppUser appUser;

    @BeforeEach
    void setUp() {
        appUser = new AppUser();
        appUser.setNik("dummy1");
        List<Role> roles = new ArrayList<>();
        appUser.setRoles(roles);
    }

    @Test
    void itShouldRegisterCustomerAndReturnStatusCreated() throws Exception {
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.registerCustomer(any(AppUser.class))).thenReturn(userDTO);
        String message = String.format(ResponseMessage.REGISTER, ResponseMessage.CUSTOMER);
        Response<UserDTO> response = new Response<>();
        response.setMessage(message);
        response.setData(userDTO);
        mockMvc.perform(post("/api/auth/register-customer")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).registerCustomer(any(AppUser.class));
    }

    @Test
    void itShouldRegisterStaffAndReturnStatusCreated() throws Exception {
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.registerStaff(any(AppUser.class))).thenReturn(userDTO);
        String message = String.format(ResponseMessage.REGISTER, ResponseMessage.STAFF);
        Response<UserDTO> response = new Response<>();
        response.setMessage(message);
        response.setData(userDTO);
        mockMvc.perform(post("/api/auth/register-staff")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).registerStaff(any(AppUser.class));
    }

    @Test
    void itShouldRegisterSupervisorAndReturnStatusCreated() throws Exception{
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.registerSupervisor(any(AppUser.class))).thenReturn(userDTO);
        String message = String.format(ResponseMessage.REGISTER, ResponseMessage.SUPERVISOR);
        Response<UserDTO> response = new Response<>();
        response.setMessage(message);
        response.setData(userDTO);
        mockMvc.perform(post("/api/auth/register-supervisor")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).registerSupervisor(any(AppUser.class));
    }

    @Test
    void itShouldRegisterManagerAndReturnStatusCreated() throws Exception {
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.registerManager(any(AppUser.class))).thenReturn(userDTO);
        String message = String.format(ResponseMessage.REGISTER, ResponseMessage.MANAGER);
        Response<UserDTO> response = new Response<>();
        response.setMessage(message);
        response.setData(userDTO);
        mockMvc.perform(post("/api/auth/register-manager")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).registerManager(any(AppUser.class));
    }

    @Test
    void itShouldLoginAndReturnStatusOK() throws Exception {
        UserDTO userDTO1 = new UserDTO(appUser);
        UserDetailsImpl userDetails = new UserDetailsImpl(appUser);
        LoginDTO loginDTO = new LoginDTO(userDetails, "sqhasajsiasj@5678");
        when(authService.login(any(AppUser.class))).thenReturn(loginDTO);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginDTO)))
                .andExpect(status().isOk());

        verify(authService, times(1)).login(any());
    }

    @Test
    void itShouldGetUserByNikAndReturnStatusOK() throws Exception{
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.readUserByNik("dummy1")).thenReturn(userDTO);
        Response<UserDTO> response = new Response<>();
        response.setMessage("Successfully get user by NIK");
        response.setData(userDTO);
        mockMvc.perform(get("/api/auth/users/dummy1")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).readUserByNik(any());
    }

    @Test
    void itShouldGetUserByUserIdAndReturnStatusOK() throws Exception {
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.readUserByUserId("dummy")).thenReturn(userDTO);
        Response<UserDTO> response = new Response<>();
        response.setMessage("Successfully get user by user id");
        response.setData(userDTO);
        mockMvc.perform(get("/api/auth/users-id/dummy")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).readUserByUserId(any());
    }

    @Test
    void itShouldGetUserByToken() throws Exception {
        UserDTO userDTO = new UserDTO(appUser);
        when(authService.getByToken(any())).thenReturn(userDTO);

        Response<UserDTO> response = new Response<>();
        response.setMessage("Successfully get user");
        response.setData(userDTO);

        mockMvc.perform(get("/api/auth/users/me")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(authService, times(1)).getByToken(any());
    }

}