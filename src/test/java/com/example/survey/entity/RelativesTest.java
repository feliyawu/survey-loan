package com.example.survey.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelativesTest {

    @Test
    void itShouldGetRelativesIdAndReturnRelativesId() {
        Relatives relatives = new Relatives();
        relatives.setRelativesId("001");
        assertTrue(relatives.getRelativesId() == "001");
    }

    @Test
    void itShouldGetRelativesIdAndNotReturnRelativesId() {
        Relatives relatives = new Relatives();
        relatives.setRelativesId("001");
        assertNotEquals("002", relatives.getRelativesId());
    }

    @Test
    void itShouldSetRelativesId() {
        Relatives relatives = new Relatives();
        relatives.setRelativesId("001");
        assertTrue(relatives.getRelativesId() == "001");
    }

    @Test
    void itShouldNotSetRelativesId() {
        Relatives relatives = new Relatives();
        relatives.setRelativesId("001");
        assertNotEquals("002", relatives.getRelativesId());
    }

    @Test
    void itShouldGetRelativesNameAndReturnRelativesName() {
        Relatives relatives = new Relatives();
        relatives.setRelativesName("dummy");
        assertTrue(relatives.getRelativesName() == "dummy");
    }

    @Test
    void itShouldGetRelativesNameAndNotReturnRelativesName() {
        Relatives relatives = new Relatives();
        relatives.setRelativesName("dummy");
        assertNotEquals("dummies", relatives.getRelativesName());
    }

    @Test
    void itShouldSetRelativesName() {
        Relatives relatives = new Relatives();
        relatives.setRelativesName("dummy");
        assertTrue(relatives.getRelativesName() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesName() {
        Relatives relatives = new Relatives();
        relatives.setRelativesName("dummy");
        assertNotEquals("dummies", relatives.getRelativesName());
    }

    @Test
    void itShouldGetRelativesRelationAndReturnRelativesRelation() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRelation("dummy");
        assertTrue(relatives.getRelativesRelation() == "dummy");
    }

    @Test
    void itShouldGetRelativesRelationAndNotReturnRelativesRelation() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRelation("dummy");
        assertNotEquals("dummies", relatives.getRelativesRelation());
    }

    @Test
    void itShouldSetRelativesRelation() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRelation("dummy");
        assertTrue(relatives.getRelativesRelation() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesRelation() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRelation("dummy");
        assertNotEquals("dummies", relatives.getRelativesRelation());
    }

    @Test
    void itShouldGetRelativesPhoneNumberAndReturnRelativesPhoneNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesPhoneNumber("dummy");
        assertTrue(relatives.getRelativesPhoneNumber() == "dummy");
    }

    @Test
    void itShouldGetRelativesPhoneNumberAndNotReturnRelativesPhoneNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesPhoneNumber("dummy");
        assertNotEquals("dummies", relatives.getRelativesPhoneNumber());
    }

    @Test
    void itShouldSetRelativesPhoneNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesPhoneNumber("dummy");
        assertTrue(relatives.getRelativesPhoneNumber() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesPhoneNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesPhoneNumber("dummy");
        assertNotEquals("dummies", relatives.getRelativesPhoneNumber());
    }

    @Test
    void itShouldGetRelativesCellNumberAndReturnRelativesCellNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCellNumber("dummy");
        assertTrue(relatives.getRelativesCellNumber() == "dummy");
    }

    @Test
    void itShouldGetRelativesCellNumberAndNotReturnRelativesCellNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCellNumber("dummy");
        assertNotEquals("dummies", relatives.getRelativesCellNumber());
    }

    @Test
    void itShouldSetRelativesCellNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCellNumber("dummy");
        assertTrue(relatives.getRelativesCellNumber() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesCellNumber() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCellNumber("dummy");
        assertNotEquals("dummies",relatives.getRelativesCellNumber());
    }

    @Test
    void itShouldGetRelativesAddressAndReturnRelativesAddress() {
        Relatives relatives = new Relatives();
        relatives.setRelativesAddress("dummy");
        assertTrue(relatives.getRelativesAddress() == "dummy");
    }

    @Test
    void itShouldGetRelativesAddressAndNotReturnRelativesAddress() {
        Relatives relatives = new Relatives();
        relatives.setRelativesAddress("dummy");
        assertNotEquals("dummies", relatives.getRelativesAddress());
    }

    @Test
    void itShouldSetRelativesAddress() {
        Relatives relatives = new Relatives();
        relatives.setRelativesAddress("dummy");
        assertTrue(relatives.getRelativesAddress() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesAddress() {
        Relatives relatives = new Relatives();
        relatives.setRelativesAddress("dummy");
        assertNotEquals("dummies", relatives.getRelativesAddress());
    }

    @Test
    void itShouldGetRelativesRtAndReturnRelativesRt() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRt("dummy");
        assertTrue(relatives.getRelativesRt() == "dummy");
    }

    @Test
    void itShouldGetRelativesRtAndNotReturnRelativesRt() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRt("dummy");
        assertNotEquals("dummies", relatives.getRelativesRt());
    }

    @Test
    void itShouldSetRelativesRt() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRt("dummy");
        assertTrue(relatives.getRelativesRt() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesRt() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRt("dummy");
        assertNotEquals("dummies", relatives.getRelativesRt());
    }

    @Test
    void itShouldGetRelativesRwAndReturnRelativesRw() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRw("dummy");
        assertTrue(relatives.getRelativesRw() == "dummy");
    }

    @Test
    void itShouldGetRelativesRwAndNotReturnRelativesRw() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRw("dummy");
        assertNotEquals("dummies", relatives.getRelativesRw());
    }

    @Test
    void itShouldSetRelativesRw() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRw("dummy");
        assertTrue(relatives.getRelativesRw() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesRw() {
        Relatives relatives = new Relatives();
        relatives.setRelativesRw("dummy");
        assertNotEquals( "dummies", relatives.getRelativesRw());
    }

    @Test
    void itShouldGetRelativesWardAndReturnRelativesWard() {
        Relatives relatives = new Relatives();
        relatives.setRelativesWard("dummy");
        assertTrue(relatives.getRelativesWard() == "dummy");
    }

    @Test
    void itShouldGetRelativesWardAndNotReturnRelativesWard() {
        Relatives relatives = new Relatives();
        relatives.setRelativesWard("dummy");
        assertNotEquals("dummies", relatives.getRelativesWard());
    }

    @Test
    void itShouldSetRelativesWard() {
        Relatives relatives = new Relatives();
        relatives.setRelativesWard("dummy");
        assertTrue(relatives.getRelativesWard() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesWard() {
        Relatives relatives = new Relatives();
        relatives.setRelativesWard("dummy");
        assertNotEquals("dummies", relatives.getRelativesWard());
    }

    @Test
    void itShouldGetRelativesDistrictAndReturnRelativesDistrict() {
        Relatives relatives = new Relatives();
        relatives.setRelativesDistrict("dummy");
        assertTrue(relatives.getRelativesDistrict() == "dummy");
    }

    @Test
    void itShouldGetRelativesDistrictAndNotReturnRelativesDistrict() {
        Relatives relatives = new Relatives();
        relatives.setRelativesDistrict("dummy");
        assertNotEquals("dummies", relatives.getRelativesDistrict());
    }

    @Test
    void itShouldSetRelativesDistrict() {
        Relatives relatives = new Relatives();
        relatives.setRelativesDistrict("dummy");
        assertTrue(relatives.getRelativesDistrict() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesDistrict() {
        Relatives relatives = new Relatives();
        relatives.setRelativesDistrict("dummy");
        assertNotEquals("dummies", relatives.getRelativesDistrict());
    }

    @Test
    void itShouldGetRelativesCityAndReturnRelativesCity() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCity("dummy");
        assertTrue(relatives.getRelativesCity() == "dummy");
    }

    @Test
    void itShouldGetRelativesCityAndNotReturnRelativesCity() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCity("dummy");
        assertNotEquals("dummies", relatives.getRelativesCity());
    }

    @Test
    void itShouldSetRelativesCity() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCity("dummy");
        assertTrue(relatives.getRelativesCity() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesCity() {
        Relatives relatives = new Relatives();
        relatives.setRelativesCity("dummy");
        assertNotEquals("dummies", relatives.getRelativesCity());
    }

    @Test
    void itShouldGetRelativesProvinceAndReturnRelativesProvince() {
        Relatives relatives = new Relatives();
        relatives.setRelativesProvince("dummy");
        assertTrue(relatives.getRelativesProvince() == "dummy");
    }

    @Test
    void itShouldGetRelativesProvinceAndNotReturnRelativesProvince() {
        Relatives relatives = new Relatives();
        relatives.setRelativesProvince("dummy");
        assertNotEquals("dummies", relatives.getRelativesProvince());
    }

    @Test
    void itShouldSetRelativesProvince() {
        Relatives relatives = new Relatives();
        relatives.setRelativesProvince("dummy");
        assertTrue(relatives.getRelativesProvince() == "dummy");
    }

    @Test
    void itShouldNotSetRelativesProvince() {
        Relatives relatives = new Relatives();
        relatives.setRelativesProvince("dummy");
        assertNotEquals("dummies", relatives.getRelativesProvince());
    }
}