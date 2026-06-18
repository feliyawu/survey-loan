package com.example.survey.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProfileTest {

    @Test
    void itShouldGetProfileIdAndReturnProfileId() {
        Profile profile = new Profile();
        profile.setProfileId("12345");
        assertTrue(profile.getProfileId() == "12345");
    }

    @Test
    void itShouldGetProfileIdAndNotReturnProfileId() {
        Profile profile = new Profile();
        profile.setProfileId("12345");
        assertNotEquals("1234", profile.getProfileId());
    }

    @Test
    void itShouldSetProfileId() {
        Profile profile = new Profile();
        profile.setProfileId("12345");
        assertTrue(profile.getProfileId() == "12345");
    }

    @Test
    void itShouldNotSetProfileId() {
        Profile profile = new Profile();
        profile.setProfileId("12345");
        assertNotEquals("1234",profile.getProfileId());
    }

    @Test
    void itShouldGetBreadwinnerAndReturnBreadwinner() {
        Profile profile = new Profile();
        profile.setBreadwinner(true);
        assertTrue(profile.getBreadwinner() == true);
    }

    @Test
    void itShouldGetBreadwinnerAndNotReturnBreadwinner() {
        Profile profile = new Profile();
        profile.setBreadwinner(true);
        assertNotEquals(false, profile.getBreadwinner());
    }

    @Test
    void itShouldSetBreadwinner() {
        Profile profile = new Profile();
        profile.setBreadwinner(true);
        assertTrue(profile.getBreadwinner() == true);
    }

    @Test
    void itShouldNotSetBreadwinner() {
        Profile profile = new Profile();
        profile.setBreadwinner(true);
        assertNotEquals(false, profile.getBreadwinner());
    }

    @Test
    void itShouldGetLiteracyAbilityAndReturnLiteracyAbility() {
        Profile profile = new Profile();
        profile.setLiteracyAbility(true);
        assertTrue(profile.getLiteracyAbility() == true);
    }

    @Test
    void itShouldGetLiteracyAbilityAndNotReturnLiteracyAbility() {
        Profile profile = new Profile();
        profile.setLiteracyAbility(true);
        assertNotEquals(false, profile.getLiteracyAbility());
    }

    @Test
    void itShouldSetLiteracyAbility() {
        Profile profile = new Profile();
        profile.setLiteracyAbility(true);
        assertTrue(profile.getLiteracyAbility() == true);
    }

    @Test
    void itShouldNotSetLiteracyAbility() {
        Profile profile = new Profile();
        profile.setLiteracyAbility(true);
        assertNotEquals(false, profile.getLiteracyAbility());
    }

    @Test
    void itShouldGetTransportationOwnerAndReturnTransportationOwner() {
        Profile profile = new Profile();
        profile.setTransportationOwner(true);
        assertTrue(profile.getTransportationOwner() == true);
    }

    @Test
    void itShouldGetTransportationOwnerAndNotReturnTransportationOwner() {
        Profile profile = new Profile();
        profile.setTransportationOwner(true);
        assertNotEquals(false, profile.getTransportationOwner());
    }

    @Test
    void itShouldSetTransportationOwner() {
        Profile profile = new Profile();
        profile.setTransportationOwner(true);
        assertTrue(profile.getTransportationOwner() == true);
    }

    @Test
    void itShouldNotSetTransportationOwner() {
        Profile profile = new Profile();
        profile.setTransportationOwner(true);
        assertNotEquals(false, profile.getTransportationOwner());
    }

    @Test
    void itShouldGetInsuranceOwnerAndReturnInsuranceOwner() {
        Profile profile = new Profile();
        profile.setInsuranceOwner(true);
        assertTrue(profile.getInsuranceOwner() == true);
    }

    @Test
    void itShouldGetInsuranceOwnerAndNotReturnInsuranceOwner() {
        Profile profile = new Profile();
        profile.setInsuranceOwner(true);
        assertNotEquals(false, profile.getInsuranceOwner());
    }

    @Test
    void itShouldSetInsuranceOwner() {
        Profile profile = new Profile();
        profile.setInsuranceOwner(true);
        assertTrue(profile.getInsuranceOwner() == true);
    }

    @Test
    void itShouldNotSetInsuranceOwner() {
        Profile profile = new Profile();
        profile.setInsuranceOwner(true);
        assertNotEquals(false, profile.getInsuranceOwner());
    }

    @Test
    void itShouldGetInternetAccessAndReturnInternetAccess() {
        Profile profile = new Profile();
        profile.setInternetAccess(true);
        assertTrue(profile.getInternetAccess() == true);
    }

    @Test
    void itShouldGetInternetAccessAndNotReturnInternetAccess() {
        Profile profile = new Profile();
        profile.setInternetAccess(true);
        assertNotEquals(false, profile.getInternetAccess());
    }

    @Test
    void itShouldSetInternetAccess() {
        Profile profile = new Profile();
        profile.setInternetAccess(true);
        assertTrue(profile.getInternetAccess() == true);
    }

    @Test
    void itShouldNotSetInternetAccess() {
        Profile profile = new Profile();
        profile.setInternetAccess(true);
        assertNotEquals(false, profile.getInternetAccess());
    }
}