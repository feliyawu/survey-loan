package com.example.survey.entity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SurveyTest {

    @Test
    void itShouldGetAndReturnSurveyId() {
        Survey survey = new Survey();
        survey.setSurveyId("001A");
        assertTrue(survey.getSurveyId() == "001A");
    }

    @Test
    void itShouldGetSurveyIdAndNotReturnSurveyId() {
        Survey survey = new Survey();
        survey.setSurveyId("001AA");
        assertNotEquals("001A", survey.getSurveyId());
    }

    @Test
    void itShouldSetSurveyId() {
        Survey survey = new Survey();
        survey.setSurveyId("001A");
        assertTrue(survey.getSurveyId() == "001A");
    }

    @Test
    void itShouldNotSetSurveyId() {
        Survey survey = new Survey();
        survey.setSurveyId("001A");
        assertNotEquals("001AB", survey.getSurveyId());
    }

    @Test
    void itShouldGetSurveyData() {
        Survey survey = new Survey();
        SurveyData surveyData = new SurveyData("001");
        survey.setSurveyData(surveyData);
        assertTrue(survey.getSurveyData() == surveyData);
    }

    @Test
    void itShouldGetSurveyDataAndNotReturnSurveyData() {
        Survey survey = new Survey();
        SurveyData surveyData = new SurveyData("001");
        survey.setSurveyData(surveyData);
        assertNotEquals("0001", survey.getSurveyData());
    }

    @Test
    void itShouldSetSurveyData() {
        Survey survey = new Survey();
        SurveyData surveyData = new SurveyData("001");
        survey.setSurveyData(surveyData);
        assertTrue(survey.getSurveyData() == surveyData);
    }

    @Test
    void itShouldNotSetSurveyData() {
        Survey survey = new Survey();
        SurveyData surveyData = new SurveyData("001");
        survey.setSurveyData(surveyData);
        assertNotEquals("002", survey.getSurveyData());
    }

    @Test
    void itShouldGetProfileAndReturnProfile() {
        Survey survey = new Survey();
        Profile profile = new Profile("001");
        survey.setProfile(profile);
        assertTrue(survey.getProfile() == profile);
    }

    @Test
    void itShouldGetProfileAndNotReturnProfile() {
        Survey survey = new Survey();
        Profile profile = new Profile("001");
        survey.setProfile(profile);
        assertNotEquals("002", survey.getProfile());
    }

    @Test
    void itShouldSetProfile() {
        Survey survey = new Survey();
        Profile profile = new Profile("001");
        survey.setProfile(profile);
        assertTrue(survey.getProfile() == profile);
    }

    @Test
    void itShouldNotSetProfile() {
        Survey survey = new Survey();
        Profile profile = new Profile("001");
        survey.setProfile(profile);
        assertNotEquals("002", survey.getProfile());
    }

    @Test
    void itShouldGetSpouseAndReturnSpouse() {
        Survey survey = new Survey();
        Spouse spouse = new Spouse("001");
        survey.setSpouse(spouse);
        assertTrue(survey.getSpouse() == spouse);
    }

    @Test
    void itShouldGetSpouseAndNotReturnSpouse() {
        Survey survey = new Survey();
        Spouse spouse = new Spouse("001");
        survey.setSpouse(spouse);
        assertNotEquals("002", survey.getSpouse());
    }

    @Test
    void itShouldSetSpouse() {
        Survey survey = new Survey();
        Spouse spouse = new Spouse("001");
        survey.setSpouse(spouse);
        assertTrue(survey.getSpouse() == spouse);
    }

    @Test
    void itShouldNotSetSpouse() {
        Survey survey = new Survey();
        Spouse spouse = new Spouse("001");
        survey.setSpouse(spouse);
        assertNotEquals("002", survey.getSpouse());
    }

    @Test
    void itShouldGetRelativesAndReturnRelatives() {
        Survey survey = new Survey();
        Relatives relatives = new Relatives("001");
        survey.setRelatives(relatives);
        assertTrue(survey.getRelatives() == relatives);
    }

    @Test
    void itShouldGetRelativesAndNotReturnRelatives() {
        Survey survey = new Survey();
        Relatives relatives = new Relatives("001");
        survey.setRelatives(relatives);
        assertNotEquals("002", survey.getRelatives());
    }

    @Test
    void itShouldSetRelatives() {
        Survey survey = new Survey();
        Relatives relatives = new Relatives("001");
        survey.setRelatives(relatives);
        assertTrue(survey.getRelatives() == relatives);
    }

    @Test
    void itShouldNotSetRelatives() {
        Survey survey = new Survey();
        Relatives relatives = new Relatives("001");
        survey.setRelatives(relatives);
        assertNotEquals("002", survey.getRelatives());
    }


    @Test
    void itShouldGetDeletedAndReturnDeleted() {
        Survey survey = new Survey();
        survey.setDelete(true);
        assertTrue(survey.getDelete() == true);
    }

    @Test
    void itShouldGetDeletedAndNotReturnDeleted() {
        Survey survey = new Survey();
        survey.setDelete(true);
        assertNotEquals(false, survey.getDelete());
    }

    @Test
    void itShouldSetDeleted() {
        Survey survey = new Survey();
        survey.setDelete(true);
        assertTrue(survey.getDelete() == true);
    }

    @Test
    void itShouldNotSetDeleted() {
        Survey survey = new Survey();
        survey.setDelete(true);
        assertNotEquals(false, survey.getDelete());
    }
}