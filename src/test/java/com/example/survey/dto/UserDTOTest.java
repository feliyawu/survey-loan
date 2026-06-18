package com.example.survey.dto;

import com.example.survey.entity.Role;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserDTOTest {

    @Test
    void itGetNikAndReturnNik() {
        UserDTO userDTO = new UserDTO();
        userDTO.setNik("123");
        assertTrue(userDTO.getNik() == "123");
    }

    @Test
    void itShouldSetNik() {
        UserDTO userDTO = new UserDTO();
        userDTO.setNik("123");
        assertTrue(userDTO.getNik() == "123");
    }

    @Test
    void itShouldGetRole() {
        UserDTO userDTO = new UserDTO();
        List<String> roles = new ArrayList<>();
        roles.add("STAFF");
        userDTO.setRole(roles);
        assertTrue(userDTO.getRole().size() == 1);
    }

    @Test
    void itShouldSetRole() {
        UserDTO userDTO = new UserDTO();
        List<String> roles = new ArrayList<>();
        roles.add("STAFF");
        userDTO.setRole(roles);
        assertTrue(userDTO.getRole().size() == 1);
    }
}