package com.example.survey.dto;

import com.example.survey.entity.shared.ELoanStatus;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class TransactionSearchDTOTest {

    @Test
    void itShouldGetCustomerIdAndReturnCustomerId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        CustomerDTO customerDTO = new CustomerDTO();
        transactionSearchDTO.setCustomer(customerDTO);
        assertTrue(transactionSearchDTO.getCustomer() == customerDTO);
    }

    @Test
    void itShouldGetCustomerIdAndNotReturnCustomerId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        CustomerDTO customerDTO = new CustomerDTO();
        transactionSearchDTO.setCustomer(customerDTO);
        assertNotEquals("dummy", transactionSearchDTO.getCustomer());
    }

    @Test
    void itShouldSetCustomerId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        CustomerDTO customerDTO = new CustomerDTO();
        transactionSearchDTO.setCustomer(customerDTO);
        assertTrue(transactionSearchDTO.getCustomer() == customerDTO);
    }

    @Test
    void itShouldNotSetCustomerId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        CustomerDTO customerDTO = new CustomerDTO();
        transactionSearchDTO.setCustomer(customerDTO);
        assertNotEquals("dummy", transactionSearchDTO.getCustomer());
    }

    @Test
    void itShouldGetNikAndReturnNik() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setNik("12345");
        assertTrue(transactionSearchDTO.getNik() == "12345");
    }

    @Test
    void itShouldGetNikAndNotReturnNik() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setNik("12345");
        assertNotEquals("1234",transactionSearchDTO.getNik());
    }

    @Test
    void itShouldSetNik() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setNik("12345");
        assertTrue(transactionSearchDTO.getNik() == "12345");
    }

    @Test
    void itShouldNotSetNik() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setNik("12345");
        assertNotEquals("1234",transactionSearchDTO.getNik());
    }

    @Test
    void itShouldGetFullNameAndReturnFullName() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setFullName("dummy");
        assertTrue(transactionSearchDTO.getFullName() == "dummy");
    }

    @Test
    void itShouldGetFullNameAndNotReturnFullName() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setFullName("dummy");
        assertNotEquals("dummies", transactionSearchDTO.getFullName());
    }

    @Test
    void itShouldSetFullName() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setFullName("dummy");
        assertTrue(transactionSearchDTO.getFullName() == "dummy");
    }

    @Test
    void itShouldNotSetFullName() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setFullName("dummy");
        assertNotEquals("dummies", transactionSearchDTO.getFullName());
    }

    @Test
    void itShouldGetTrxIdAndReturnTrxId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxId("12345");
        assertTrue(transactionSearchDTO.getTrxId() == "12345");
    }

    @Test
    void itShouldGetTrxIdAndNotReturnTrxId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxId("12345");
        assertNotEquals("1234", transactionSearchDTO.getTrxId());
    }

    @Test
    void itShouldSetTrxId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxId("12345");
        assertTrue(transactionSearchDTO.getTrxId() == "12345");
    }

    @Test
    void itShouldNotSetTrxId() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxId("12345");
        assertNotEquals("1234", transactionSearchDTO.getTrxId());
    }

    @Test
    void itShouldGetTrxDateAndReturnTrxDate() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        Date date = new Date();
        transactionSearchDTO.setTrxDate(date);
        assertTrue(transactionSearchDTO.getTrxDate() == date);
    }

    @Test
    void itShouldGetTrxDateAndNotReturnTrxDate() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        Date date = new Date();
        transactionSearchDTO.setTrxDate(date);
        assertNotEquals("2022-10-10", transactionSearchDTO.getTrxDate());
    }

    @Test
    void itShouldSetTrxDate() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        Date date = new Date();
        transactionSearchDTO.setTrxDate(date);
        assertTrue(transactionSearchDTO.getTrxDate() == date);
    }

    @Test
    void itShouldNotSetTrxDate() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        Date date = new Date();
        transactionSearchDTO.setTrxDate(date);
        assertNotEquals("2022-10-10", transactionSearchDTO.getTrxDate());
    }

    @Test
    void itShouldGetSurveyAndReturnSurvey() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setSurvey(true);
        assertTrue(transactionSearchDTO.getSurvey() == true);
    }

    @Test
    void itShouldGetSurveyAndNotReturnSurvey() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setSurvey(true);
        assertNotEquals(false, transactionSearchDTO.getSurvey());
    }

    @Test
    void itShouldSetSurvey() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setSurvey(true);
        assertTrue(transactionSearchDTO.getSurvey() == true);
    }

    @Test
    void itShouldNotSetSurvey() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setSurvey(true);
        assertNotEquals(false, transactionSearchDTO.getSurvey());
    }


    @Test
    void itShouldGetDeleteAndReturnBoolean() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setDelete(false);
        assertTrue(transactionSearchDTO.getDelete() == false);
    }

    @Test
    void itShouldGetDeleteAndNotReturnBoolean() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setDelete(false);
        assertNotEquals(true, transactionSearchDTO.getDelete());
    }

    @Test
    void itShouldSetDelete() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setDelete(false);
        assertTrue(transactionSearchDTO.getDelete() == false);
    }

    @Test
    void itShouldNotSetDelete() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setDelete(false);
        assertNotEquals(true, transactionSearchDTO.getDelete());
    }

    @Test
    void itShouldGetTrxStatusAndReturnTrxStatus() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxStatus(ELoanStatus.APPROVED);
        assertTrue(transactionSearchDTO.getTrxStatus() == ELoanStatus.APPROVED);
    }

    @Test
    void itShouldGetTrxStatusAndNotReturnTrxStatus() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxStatus(ELoanStatus.APPROVED);
        assertNotEquals(ELoanStatus.REJECTED, transactionSearchDTO.getTrxStatus());
    }

    @Test
    void itShouldSetTrxStatus() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxStatus(ELoanStatus.APPROVED);
        assertTrue(transactionSearchDTO.getTrxStatus() == ELoanStatus.APPROVED);
    }

    @Test
    void itShouldNotSetTrxStatus() {
        TransactionSearchDTO transactionSearchDTO = new TransactionSearchDTO();
        transactionSearchDTO.setTrxStatus(ELoanStatus.APPROVED);
        assertNotEquals(ELoanStatus.REJECTED, transactionSearchDTO.getTrxStatus());
    }
}