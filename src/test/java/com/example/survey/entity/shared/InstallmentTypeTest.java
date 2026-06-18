package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InstallmentTypeTest {

    @Test
    void itShouldGetInstallmentIdAndReturnInstallmentId() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertTrue(installmentType.getInstallmentId() == "12345");
    }

    @Test
    void itShouldGetInstallmentIdAndNotReturnInstallmentId() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertNotEquals("1234", installmentType.getInstallmentId());
    }

    @Test
    void itShouldGetInstallmentTypeAndReturnInstallmentType() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertTrue(installmentType.getInstallmentId() == "12345");
    }

    @Test
    void itShouldGetInstallmentTypeAndNotReturnInstallmentType() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertNotEquals("1234", installmentType.getInstallmentId());
    }

    @Test
    void itShouldSetInstallmentId() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertTrue(installmentType.getInstallmentId() == "12345");
    }

    @Test
    void itShouldNotSetInstallmentId() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertNotEquals("1234", installmentType.getInstallmentId());
    }

    @Test
    void itShouldSetInstallmentType() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertTrue(installmentType.getInstallmentId() == "12345");
    }

    @Test
    void itShouldNotSetInstallmentType() {
        InstallmentType installmentType = new InstallmentType();
        installmentType.setInstallmentId("12345");
        assertNotEquals("1234", installmentType.getInstallmentId());
    }
}