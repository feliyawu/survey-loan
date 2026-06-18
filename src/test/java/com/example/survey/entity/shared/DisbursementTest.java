package com.example.survey.entity.shared;

import com.example.survey.entity.Transaction;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DisbursementTest {

    @Test
    void itShouldGetDisbursementIdAndReturnDisbursementId() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDisbursementId("12345");
        assertTrue(disbursement.getDisbursementId() == "12345");
    }

    @Test
    void itShouldGetDisbursementIdAndNotReturnDisbursementId() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDisbursementId("12345");
        assertNotEquals("123456", disbursement.getDisbursementId());
    }

    @Test
    void itShouldSetDisbursementId() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDisbursementId("12345");
        assertTrue(disbursement.getDisbursementId() == "12345");
    }

    @Test
    void itShouldNotSetDisbursementId() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDisbursementId("12345");
        assertNotEquals("123456", disbursement.getDisbursementId());
    }

    @Test
    void itShouldGetDisbursementDateAndReturnDisbursementDate() {
        Disbursement disbursement = new Disbursement();
        Date date = new Date();
        disbursement.setDisbursementDate(date);
        assertTrue(disbursement.getDisbursementDate() == date);
    }

    @Test
    void itShouldGetDisbursementDateAndNotReturnDisbursementDate() {
        Disbursement disbursement = new Disbursement();
        Date date = new Date();
        disbursement.setDisbursementDate(date);
        assertNotEquals("2022-09-09", disbursement.getDisbursementDate());
    }

    @Test
    void itShouldSetDisbursementDate() {
        Disbursement disbursement = new Disbursement();
        Date date = new Date();
        disbursement.setDisbursementDate(date);
        assertTrue(disbursement.getDisbursementDate() == date);
    }

    @Test
    void itShouldNotSetDisbursementDate() {
        Disbursement disbursement = new Disbursement();
        Date date = new Date();
        disbursement.setDisbursementDate(date);
        assertNotEquals("2022-09-09", disbursement.getDisbursementDate());
    }

    @Test
    void itShouldGetCustomerBankAndReturnCustomerBank() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerBank("dummy");
        assertTrue(disbursement.getCustomerBank() == "dummy");
    }

    @Test
    void itShouldGetCustomerBankAndNotReturnCustomerBank() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerBank("dummy");
        assertNotEquals("dummies", disbursement.getCustomerBank());
    }


    @Test
    void itShouldSetCustomerBank() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerBank("dummy");
        assertTrue(disbursement.getCustomerBank() == "dummy");
    }

    @Test
    void itShouldNotSetCustomerBank() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerBank("dummy");
        assertNotEquals("dummies", disbursement.getCustomerBank());
    }

    @Test
    void itShouldGetCustomerAccountNameAndReturnCustomerAccountName() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountName("dummy");
        assertTrue(disbursement.getCustomerAccountName() == "dummy");
    }

    @Test
    void itShouldGetCustomerAccountNameAndNotReturnCustomerAccountName() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountName("dummy");
        assertNotEquals("dummies", disbursement.getCustomerAccountName());
    }

    @Test
    void itShouldSetCustomerAccountNameAndReturnCustomerAccountName() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountName("dummy");
        assertTrue(disbursement.getCustomerAccountName() == "dummy");
    }

    @Test
    void itShouldSetCustomerAccountNameAndNotReturnCustomerAccountName() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountName("dummy");
        assertNotEquals("dummies", disbursement.getCustomerAccountName());
    }

    @Test
    void itShouldGetCustomerAccountNumberAndReturnCustomerAccountNumber() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountNumber("123456789");
        assertTrue(disbursement.getCustomerAccountNumber() == "123456789");
    }

    @Test
    void itShouldGetCustomerAccountNumberAndNotReturnCustomerAccountNumber() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountNumber("123456789");
        assertNotEquals("12345678", disbursement.getCustomerAccountNumber());
    }

    @Test
    void itShouldSetCustomerAccountNumberAndReturnCustomerAccountNumber() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountNumber("12345");
        assertTrue(disbursement.getCustomerAccountNumber() == "12345");
    }

    @Test
    void itShouldSetCustomerAccountNumberAndNotReturnCustomerAccountNumber() {
        Disbursement disbursement = new Disbursement();
        disbursement.setCustomerAccountNumber("12345");
        assertNotEquals("1234", disbursement.getCustomerAccountNumber());
    }

    @Test
    void itShouldGetTrxIdAndReturnTrxId() {
        Disbursement disbursement = new Disbursement();
        Transaction transaction = new Transaction();
        disbursement.setTrxId(transaction);
        assertTrue(disbursement.getTrxId() == transaction);
    }

    @Test
    void itShouldGetTrxIdAndNotReturnTrxId() {
        Disbursement disbursement = new Disbursement();
        Transaction transaction = new Transaction();
        disbursement.setTrxId(transaction);
        assertNotEquals("dummy", disbursement.getTrxId());
    }

    @Test
    void itShouldSetTrxId() {
        Disbursement disbursement = new Disbursement();
        Transaction transaction = new Transaction();
        disbursement.setTrxId(transaction);
        assertTrue(disbursement.getTrxId() == transaction);
    }

    @Test
    void itShouldNotSetTrxId() {
        Disbursement disbursement = new Disbursement();
        Transaction transaction = new Transaction();
        disbursement.setTrxId(transaction);
        assertNotEquals("dummy", disbursement.getTrxId());
    }

    @Test
    void itShouldGetDeleteAndReturnDelete() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDelete(false);
        assertTrue(disbursement.getDelete() == false);
    }

    @Test
    void itShouldGetDeleteAndNotReturnDelete() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDelete(false);
        assertNotEquals(true, disbursement.getDelete());
    }

    @Test
    void itShouldSetDelete() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDelete(false);
        assertTrue(disbursement.getDelete() == false);
    }

    @Test
    void itShouldNotSetDelete() {
        Disbursement disbursement = new Disbursement();
        disbursement.setDelete(false);
        assertNotEquals(true, disbursement.getDelete());
    }
}