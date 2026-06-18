package com.example.survey.entity;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppUserTest {

    @Test
    void itShouldGetUserIdAndReturnUserId() {
        AppUser appUser = new AppUser();
        appUser.setUserId("001");
        assertTrue(appUser.getUserId() == "001");
    }

    @Test
    void itShouldGetUserIdAndNotReturnUserId() {
        AppUser appUser = new AppUser();
        appUser.setUserId("001");
        assertNotEquals("002", appUser.getUserId());
    }

    @Test
    void itShouldSetUserId() {
        AppUser appUser = new AppUser();
        appUser.setUserId("001");
        assertTrue(appUser.getUserId() == "001");
    }

    @Test
    void itShouldNotSetUserId(){
        AppUser appUser = new AppUser();
        appUser.setUserId("001");
        assertNotEquals("002", appUser.getUserId());
    }

    @Test
    void itShouldGetNikAndReturnNik() {
        AppUser appUser = new AppUser();
        appUser.setNik("12345");
        assertTrue(appUser.getNik() == "12345");
    }

    @Test
    void itShouldGetNikAndNotReturnNik(){
        AppUser appUser = new AppUser();
        appUser.setNik("12345");
        assertNotEquals("09876", appUser.getNik());
    }

    @Test
    void itShouldSetNik() {
        AppUser appUser = new AppUser();
        appUser.setNik("12345");
        assertTrue(appUser.getNik() == "12345");
    }

    @Test
    void itShouldNotSetNik(){
        AppUser appUser = new AppUser();
        appUser.setNik("12345");
        assertNotEquals("09876", appUser.getNik());
    }

    @Test
    void itShouldGetPasswordAndReturnPassword() {
        AppUser appUser = new AppUser();
        appUser.setPassword("12345");
        assertTrue(appUser.getPassword() == "12345");
    }

    @Test
    void itShouldGetPasswordAndNotReturnPassword() {
        AppUser appUser = new AppUser();
        appUser.setPassword("12345");
        assertNotEquals("09876", appUser.getPassword());
    }

    @Test
    void itShouldSetPassword() {
        AppUser appUser = new AppUser();
        appUser.setPassword("12345");
        assertTrue(appUser.getPassword() == "12345");
    }

    @Test
    void itShouldNotSetPassword() {
        AppUser appUser = new AppUser();
        appUser.setPassword("12345");
        assertNotEquals("09876", appUser.getPassword());
    }

    @Test
    void itShouldGetRolesAndReturnListOfRole() {
        AppUser appUser = new AppUser();
        List<Role> roles = new ArrayList<>();
        roles.add(new Role());
        appUser.setRoles(roles);
        assertTrue(appUser.getRoles().size() == 1);
    }

    @Test
    void itShouldGetRolesAndNotReturnListOfRole() {
        AppUser appUser = new AppUser();
        List<Role> roles = new ArrayList<>();
        roles.add(new Role());
        appUser.setRoles(roles);
        assertTrue(appUser.getRoles().size() != 2);
    }

    @Test
    void itShouldSetRoles() {
        AppUser appUser = new AppUser();
        List<Role> roles = new ArrayList<>();
        roles.add(new Role());
        appUser.setRoles(roles);
        assertTrue(appUser.getRoles().size() == 1);
    }

    @Test
    void itShouldNotSetRoles() {
        AppUser appUser = new AppUser();
        List<Role> roles = new ArrayList<>();
        roles.add(new Role());
        appUser.setRoles(roles);
        assertTrue(appUser.getRoles().size() != 2);
    }
}