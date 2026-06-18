package com.example.survey.dto;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LoginDTOTest {

    @Test
    void itShouldGetNikAndReturnNik() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNik("12345");
        assertTrue(loginDTO.getNik() == "12345");
    }

    @Test
    void itShouldGetNikAndNotReturnNik() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNik("12345");
        assertNotEquals("1234",loginDTO.getNik());
    }

    @Test
    void itShouldSetNik() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNik("12345");
        assertTrue(loginDTO.getNik() == "12345");
    }

    @Test
    void itShouldNotSetNik() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setNik("12345");
        assertNotEquals("1234", loginDTO.getNik());
    }

    @Test
    void itShouldGetRoleAndReturnRole() {
        LoginDTO loginDTO = new LoginDTO();
        List<String> role = new ArrayList<>();
        loginDTO.setRole(role);
        assertTrue(loginDTO.getRole() == role);
    }

    @Test
    void itShouldGetRoleAndNotReturnRole() {
        LoginDTO loginDTO = new LoginDTO();
        List<String> role = new ArrayList<>();
        loginDTO.setRole(role);
        assertNotEquals("role", loginDTO.getRole());
    }

    @Test
    void itShouldSetRole() {
        LoginDTO loginDTO = new LoginDTO();
        List<String> role = new ArrayList<>();
        loginDTO.setRole(role);
        assertTrue(loginDTO.getRole() == role);
    }

    @Test
    void itShouldNotSetRole() {
        LoginDTO loginDTO = new LoginDTO();
        List<String> role = new ArrayList<>();
        loginDTO.setRole(role);
        assertNotEquals("role", loginDTO.getRole());
    }

    @Test
    void itShouldGetTokenAndReturnToken() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setToken("12345");
        assertTrue(loginDTO.getToken() == "12345");
    }

    @Test
    void itShouldGetTokenAndNotReturnToken() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setToken("12345");
        assertNotEquals("1234", loginDTO.getToken());
    }

    @Test
    void itShouldSetToken() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setToken("12345");
        assertTrue(loginDTO.getToken() == "12345");
    }

    @Test
    void itShouldNotSetToken() {
        LoginDTO loginDTO = new LoginDTO();
        loginDTO.setToken("12345");
        assertNotEquals("1234", loginDTO.getToken());
    }
}