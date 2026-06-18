package com.example.survey.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void itShouldGetRoleIdAndReturnRoleId() {
        Role role = new Role();
        role.setRoleId("001");
        assertTrue(role.getRoleId() == "001");
    }

    @Test
    void itShouldGetRoleIdAndNotReturnRoleId() {
        Role role = new Role();
        role.setRoleId("001");
        assertNotEquals("002", role.getRoleId());
    }

    @Test
    void itShouldSetRoleId() {
        Role role = new Role();
        role.setRoleId("001");
        assertTrue(role.getRoleId() == "001");
    }

    @Test
    void itShouldNotSetRoleId() {
        Role role = new Role();
        role.setRoleId("001");
        assertNotEquals("002", role.getRoleId());
    }

    @Test
    void itShouldGetRoleNameAndReturnRoleName() {
        Role role = new Role();
        role.setRoleName(ERole.ROLE_CUSTOMER);
        assertTrue(role.getRoleName() == ERole.ROLE_CUSTOMER);
    }

    @Test
    void itShouldGetRoleNameAndNotReturnRoleName() {
        Role role = new Role();
        role.setRoleName(ERole.ROLE_CUSTOMER);
        assertNotEquals(ERole.ROLE_MANAGER, role.getRoleName());
    }

    @Test
    void itShouldSetRoleName() {
        Role role = new Role();
        role.setRoleName(ERole.ROLE_CUSTOMER);
        assertTrue(role.getRoleName() == ERole.ROLE_CUSTOMER);
    }

    @Test
    void itShouldNotSetRoleName() {
        Role role = new Role();
        role.setRoleName(ERole.ROLE_CUSTOMER);
        assertNotEquals(ERole.ROLE_MANAGER, role.getRoleName());
    }
}