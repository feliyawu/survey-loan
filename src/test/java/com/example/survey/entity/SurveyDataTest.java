package com.example.survey.entity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SurveyDataTest {

    @Test
    void itShouldGetAndReturnSurveyDataId() {
        SurveyData surveyData = new SurveyData();
        surveyData.setSurveyDataId("abc123");
        assertTrue(surveyData.getSurveyDataId() == "abc123");
    }

    @Test
    void itShouldGetSurveyDataIdAndNotReturnSurveyDataId() {
        SurveyData surveyData = new SurveyData();
        surveyData.setSurveyDataId("abc123");
        assertNotEquals("abc12", surveyData.getSurveyDataId());
    }

    @Test
    void itShouldSetSurveyDataId() {
        SurveyData surveyData = new SurveyData();
        surveyData.setSurveyDataId("abc123");
        assertTrue(surveyData.getSurveyDataId() == "abc123");
    }

    @Test
    void itShouldNotSetSurveyDataId() {
        SurveyData surveyData = new SurveyData();
        surveyData.setSurveyDataId("abc12");
        assertNotEquals("abc123", surveyData.getSurveyDataId());
    }

    @Test
    void itShouldGetAndReturnMothersMaidenName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setMothersMaidenName("Lisa");
        assertTrue(surveyData.getMothersMaidenName() == "Lisa");
    }

    @Test
    void itShouldGetMothersMaidenNameAndNotReturnMothersMaidenName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setMothersMaidenName("Lisa");
        assertNotEquals("Lisaa", surveyData.getMothersMaidenName());
    }

    @Test
    void itShouldSetMothersMaidenName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setMothersMaidenName("Lisa");
        assertTrue(surveyData.getMothersMaidenName() == "Lisa");
    }

    @Test
    void itShouldNotSetMothersMaidenName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setMothersMaidenName("Lisaa");
        assertNotEquals("Lisa", surveyData.getMothersMaidenName());
    }

    @Test
    void itShouldGetAndReturnLatestEducationalLevel() {
        SurveyData surveyData = new SurveyData();
        surveyData.setLatestEducationalLevel("S1");
        assertTrue(surveyData.getLatestEducationalLevel() == "S1");
    }

    @Test
    void itShouldGetLatestEducationalLevelAndNotReturnLatestEducationalLevel() {
        SurveyData surveyData = new SurveyData();
        surveyData.setLatestEducationalLevel("S2");
        assertNotEquals("S1", surveyData.getLatestEducationalLevel());
    }

    @Test
    void itShouldSetLatestEducationalLevel() {
        SurveyData surveyData = new SurveyData();
        surveyData.setLatestEducationalLevel("S1");
        assertTrue(surveyData.getLatestEducationalLevel() == "S1");
    }

    @Test
    void itShouldNotSetLatestEducationalLevel() {
        SurveyData surveyData = new SurveyData();
        surveyData.setLatestEducationalLevel("S2");
        assertNotEquals("S1", surveyData.getLatestEducationalLevel());
    }

    @Test
    void itShouldGetAndReturnDependents() {
        SurveyData surveyData = new SurveyData();
        surveyData.setDependents(2);
        assertTrue(surveyData.getDependents() == 2);
    }

    @Test
    void itShouldGetDependentsAndNotReturnDependents() {
        SurveyData surveyData = new SurveyData();
        surveyData.setDependents(2);
        assertNotEquals(20, surveyData.getDependents());
    }

    @Test
    void itShouldSetDependents() {
        SurveyData surveyData = new SurveyData();
        surveyData.setDependents(2);
        assertTrue(surveyData.getDependents() == 2);
    }

    @Test
    void itShouldNotSetDependents() {
        SurveyData surveyData = new SurveyData();
        surveyData.setDependents(20);
        assertNotEquals(2, surveyData.getDependents());
    }

    @Test
    void itShouldGetAndReturnEmail() {
        SurveyData surveyData = new SurveyData();
        surveyData.setEmail("example@email.com");
        assertTrue(surveyData.getEmail() == "example@email.com");
    }

    @Test
    void itShouldGetEmailAndNotReturnEmail() {
        SurveyData surveyData = new SurveyData();
        surveyData.setEmail("example@email.com");
        assertNotEquals("survey@email.com", surveyData.getEmail());
    }

    @Test
    void itShouldSetEmail() {
        SurveyData surveyData = new SurveyData();
        surveyData.setEmail("example@email.com");
        assertTrue(surveyData.getEmail() == "example@email.com");
    }

    @Test
    void itShouldNotSetEmail() {
        SurveyData surveyData = new SurveyData();
        surveyData.setEmail("examp@email.com");
        assertNotEquals("example@email.com", surveyData.getEmail() );
    }

    @Test
    void itShouldGetAndReturnBankName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setBankName("Danamon");
        assertTrue(surveyData.getBankName() == "Danamon");
    }

    @Test
    void itShouldGetBankNameAndNotReturnBankName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setBankName("Danamon");
        assertNotEquals("Danamon123", surveyData.getBankName());
    }

    @Test
    void itShouldSetBankName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setBankName("Danamon");
        assertTrue(surveyData.getBankName() == "Danamon");
    }

    @Test
    void itShouldNotSetBankName() {
        SurveyData surveyData = new SurveyData();
        surveyData.setBankName("Danamon123");
        assertNotEquals("Danamon", surveyData.getBankName());
    }

    @Test
    void itShouldGetAndReturnAccount_name() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountName("Lisa");
        assertTrue(surveyData.getAccountName() == "Lisa");
    }

    @Test
    void itShouldGetAccount_nameAndNotReturnAccount_name() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountName("Lisa");
        assertNotEquals("Lisa123", surveyData.getAccountName());
    }

    @Test
    void itShouldSetAccount_name() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountName("Lisa");
        assertTrue(surveyData.getAccountName() == "Lisa");
    }

    @Test
    void itShouldNotSetAccount_name() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountName("Lisa123");
        assertNotEquals("Lisa", surveyData.getAccountName());
    }

    @Test
    void itShouldGetAccountNumber() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountNumber("1234567890");
        assertTrue(surveyData.getAccountNumber() == "1234567890");
    }

    @Test
    void itShouldNotGetAccountNumber() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountNumber("1234567890");
        assertNotEquals("0987654321", surveyData.getAccountNumber());
    }

    @Test
    void itShouldSetAccountNumber() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountNumber("1234567890");
        assertTrue(surveyData.getAccountNumber() == "1234567890");
    }

    @Test
    void itShouldNotSetAccountNumber() {
        SurveyData surveyData = new SurveyData();
        surveyData.setAccountNumber("1234567890");
        assertNotEquals("0987654321", surveyData.getAccountNumber());
    }
}