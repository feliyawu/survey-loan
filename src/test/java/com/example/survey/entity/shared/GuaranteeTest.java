package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GuaranteeTest {

    @Test
    void itShouldGetIdAndReturnId() {
        Guarantee guarantee = new Guarantee();
        guarantee.setId("12345");
        assertTrue(guarantee.getId() == "12345");
    }

    @Test
    void itShouldGetIdAndNotReturnId() {
        Guarantee guarantee = new Guarantee();
        guarantee.setId("12345");
        assertNotEquals("123456", guarantee.getId());
    }

    @Test
    void itShouldSetId() {
        Guarantee guarantee = new Guarantee();
        guarantee.setId("12345");
        assertTrue(guarantee.getId() == "12345");
    }

    @Test
    void itShouldNotSetId() {
        Guarantee guarantee = new Guarantee();
        guarantee.setId("12345");
        assertNotEquals("123456", guarantee.getId());
    }

    @Test
    void itShouldGetNameAndReturnName() {
        Guarantee guarantee = new Guarantee();
        guarantee.setName("dummy");
        assertTrue(guarantee.getName() == "dummy");
    }

    @Test
    void itShouldGetNameAndNotReturnName() {
        Guarantee guarantee = new Guarantee();
        guarantee.setName("dummy");
        assertNotEquals("dummies", guarantee.getName());
    }

    @Test
    void itShouldSetName() {
        Guarantee guarantee = new Guarantee();
        guarantee.setName("dummy");
        assertTrue(guarantee.getName() == "dummy");
    }

    @Test
    void itShouldNotSetName() {
        Guarantee guarantee = new Guarantee();
        guarantee.setName("dummy");
        assertNotEquals("dummies", guarantee.getName());
    }

    @Test
    void itShouldGetWorthAndReturnWorth() {
        Guarantee guarantee = new Guarantee();
        guarantee.setWorth(90.90);
        assertTrue(guarantee.getWorth() == 90.90);
    }

    @Test
    void itShouldGetWorthAndNotReturnWorth() {
        Guarantee guarantee = new Guarantee();
        guarantee.setWorth(90.90);
        assertNotEquals(90.91, guarantee.getWorth());
    }

    @Test
    void itShouldSetWorth() {
        Guarantee guarantee = new Guarantee();
        guarantee.setWorth(90.90);
        assertTrue(guarantee.getWorth() == 90.90);
    }

    @Test
    void itShouldNotSetWorth() {
        Guarantee guarantee = new Guarantee();
        guarantee.setWorth(90.90);
        assertNotEquals(90.91, guarantee.getWorth());
    }
}