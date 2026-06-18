package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OccupationTest {

    @Test
    void itShouldGetOccupationIdAndReturnOccupationId() {
        Occupation occupation = new Occupation();
        occupation.setOccupationId("12345");
        assertTrue(occupation.getOccupationId() == "12345");
    }

    @Test
    void itShouldGetOccupationIdAndNotReturnOccupationId() {
        Occupation occupation = new Occupation();
        occupation.setOccupationId("12345");
        assertNotEquals("1234", occupation.getOccupationId());
    }

    @Test
    void itShouldSetOccupationId() {
        Occupation occupation = new Occupation();
        occupation.setOccupationId("12345");
        assertTrue(occupation.getOccupationId() == "12345");
    }

    @Test
    void itShouldNotSetOccupationId() {
        Occupation occupation = new Occupation();
        occupation.setOccupationId("12345");
        assertNotEquals("1234", occupation.getOccupationId());
    }

    @Test
    void itShouldGetOccupationAndReturnOccupation() {
        Occupation occupation = new Occupation();
        occupation.setOccupation("dummy");
        assertTrue(occupation.getOccupation() == "dummy");
    }

    @Test
    void itShouldGetOccupationAndNotReturnOccupation() {
        Occupation occupation = new Occupation();
        occupation.setOccupation("dummy");
        assertNotEquals("dummies", occupation.getOccupation());
    }

    @Test
    void itShouldSetOccupation() {
        Occupation occupation = new Occupation();
        occupation.setOccupation("dummy");
        assertTrue(occupation.getOccupation() == "dummy");
    }

    @Test
    void itShouldNotSetOccupation() {
        Occupation occupation = new Occupation();
        occupation.setOccupation("dummy");
        assertNotEquals("dummies", occupation.getOccupation());
    }
}