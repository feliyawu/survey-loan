package com.example.survey.entity;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class SpouseTest {

    @Test
    void itShouldGetSpouseIdAndReturnSpouseId() {
        Spouse spouse = new Spouse();
        spouse.setSpouseId("001");
        assertTrue(spouse.getSpouseId() == "001");
    }

    @Test
    void itShouldGetSpouseIdAndNotReturnSpouseId() {
        Spouse spouse = new Spouse();
        spouse.setSpouseId("001");
        assertNotEquals("002", spouse.getSpouseId());
    }

    @Test
    void itShouldSetSpouseId() {
        Spouse spouse = new Spouse();
        spouse.setSpouseId("001");
        assertTrue(spouse.getSpouseId() == "001");
    }

    @Test
    void itShouldNotSetSpouseId() {
        Spouse spouse = new Spouse();
        spouse.setSpouseId("001");
        assertNotEquals("002", spouse.getSpouseId());
    }

    @Test
    void itShouldGetSpouseNikAndReturnNik() {
        Spouse spouse = new Spouse();
        spouse.setSpouseNik("001ABC");
        assertTrue(spouse.getSpouseNik() == "001ABC");
    }

    @Test
    void itShouldGetSpouseNikAndNotReturnNik() {
        Spouse spouse = new Spouse();
        spouse.setSpouseNik("001ABC");
        assertNotEquals( "001AB", spouse.getSpouseNik());
    }

    @Test
    void itShouldSetSpouseNik() {
        Spouse spouse = new Spouse();
        spouse.setSpouseNik("001ABC");
        assertTrue(spouse.getSpouseNik() == "001ABC");
    }

    @Test
    void itShouldNotSetSpouseNik() {
        Spouse spouse = new Spouse();
        spouse.setSpouseNik("001ABC");
        assertNotEquals("001ABCD", spouse.getSpouseNik());
    }

    @Test
    void itShouldGetSpouseNameAndReturnSpouseName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseName("Test");
        assertTrue(spouse.getSpouseName() == "Test");
    }

    @Test
    void itShouldGetSpouseNameAndNotReturnSpouseName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseName("Test");
        assertNotEquals("Testing", spouse.getSpouseName());
    }

    @Test
    void itShouldSetSpouseName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseName("Test");
        assertTrue(spouse.getSpouseName() == "Test");
    }

    @Test
    void itShouldNotSetSpouseName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseName("Test");
        assertNotEquals("Testing",spouse.getSpouseName());
    }

    @Test
    void itShouldGetSpouseBirthdateAndReturnSpouseBirthdate() {
        Date date = new Date();
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthdate(date);
        assertTrue(spouse.getSpouseBirthdate() == date);
    }

    @Test
    void itShouldGetSpouseBirthdateAndNotReturnSpouseBirthdate() {
        Date date = new Date();
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthdate(date);
        assertNotEquals("2022-10-10", spouse.getSpouseBirthdate());
    }

    @Test
    void itShouldSetSpouseBirthdate() {
        Date date = new Date();
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthdate(date);
        assertTrue(spouse.getSpouseBirthdate() == date);
    }

    @Test
    void itShouldNotSetSpouseBirthdate() {
        Date date = new Date();
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthdate(date);
        assertNotEquals("2020-10-10",spouse.getSpouseBirthdate());
    }

    @Test
    void itShouldGetGenderAndReturnGender() {
        Spouse spouse = new Spouse();
        spouse.setGender("MALE");
        assertTrue(spouse.getGender() == "MALE");
    }

    @Test
    void itShouldGetGenderAndNotReturnGender() {
        Spouse spouse = new Spouse();
        spouse.setGender("MALE");
        assertNotEquals("FEMALE", spouse.getGender());
    }

    @Test
    void itShouldSetGender() {
        Spouse spouse = new Spouse();
        spouse.setGender("FEMALE");
        assertTrue(spouse.getGender() == "FEMALE");
    }

    @Test
    void itShouldNotSetGender() {
        Spouse spouse = new Spouse();
        spouse.setGender("FEMALE");
        assertNotEquals("MALE", spouse.getGender());
    }

    @Test
    void itShouldGetSpouseBirthplaceAndReturnBirthplace() {
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthplace("dummy");
        assertTrue(spouse.getSpouseBirthplace() == "dummy");
    }

    @Test
    void itShouldGetSpouseBirthplaceAndNotReturnBirthplace() {
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthplace("dummy");
        assertNotEquals("dummies", spouse.getSpouseBirthplace());
    }

    @Test
    void itShouldSetSpouseBirthplace() {
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthplace("dummy");
        assertTrue(spouse.getSpouseBirthplace() == "dummy");
    }

    @Test
    void itShouldNotSetSpouseBirthplace() {
        Spouse spouse = new Spouse();
        spouse.setSpouseBirthplace("dummy");
        assertNotEquals("dummies", spouse.getSpouseBirthplace());
    }

    @Test
    void itShouldGetSpouseMothersMaidenNameAndReturnSpouseMothersMaidenName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseMothersMaidenName("dummy");
        assertTrue(spouse.getSpouseMothersMaidenName() == "dummy");
    }

    @Test
    void itShouldGetSpouseMothersMaidenNameAndNotReturnSpouseMothersMaidenName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseMothersMaidenName("dummy");
        assertNotEquals("dummies", spouse.getSpouseMothersMaidenName());
    }

    @Test
    void itShouldSetSpouseMothersMaidenName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseMothersMaidenName("dummy");
        assertTrue(spouse.getSpouseMothersMaidenName() == "dummy");
    }

    @Test
    void itShouldNotSetSpouseMothersMaidenName() {
        Spouse spouse = new Spouse();
        spouse.setSpouseMothersMaidenName("dummy");
        assertNotEquals("dummies", spouse.getSpouseMothersMaidenName());
    }
}