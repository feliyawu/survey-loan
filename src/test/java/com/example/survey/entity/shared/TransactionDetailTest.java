package com.example.survey.entity.shared;

import com.example.survey.entity.Transaction;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class TransactionDetailTest {

    @Test
    void itShouldGetTransactionDetailIdAndReturnTransactionDetailId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setTransactionDetailId("12345");
        assertTrue(transactionDetail.getTransactionDetailId() == "12345");
    }

    @Test
    void itShouldGetTransactionDetailIdAndNotReturnTransactionDetailId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setTransactionDetailId("12345");
        assertNotEquals("1234", transactionDetail.getTransactionDetailId());
    }

    @Test
    void itShouldSetTransactionDetailId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setTransactionDetailId("12345");
        assertTrue(transactionDetail.getTransactionDetailId() == "12345");
    }

    @Test
    void itShouldNotSetTransactionDetailId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setTransactionDetailId("12345");
        assertNotEquals("1234", transactionDetail.getTransactionDetailId());
    }

    @Test
    void itShouldGetInstallmentDateAndReturnInstallmentDate() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Date date = new Date();
        transactionDetail.setInstallmentDate(date);
        assertTrue(transactionDetail.getInstallmentDate() == date);
    }

    @Test
    void itShouldGetInstallmentDateAndNotReturnInstallmentDate() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Date date = new Date();
        transactionDetail.setInstallmentDate(date);
        assertNotEquals("2022-01-01", transactionDetail.getInstallmentDate());
    }

    @Test
    void itShouldSetInstallmentDate() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Date date = new Date();
        transactionDetail.setInstallmentDate(date);
        assertTrue(transactionDetail.getInstallmentDate() == date);
    }

    @Test
    void itShouldNotSetInstallmentDate() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Date date = new Date();
        transactionDetail.setInstallmentDate(date);
        assertNotEquals("2022-01-01", transactionDetail.getInstallmentDate());
    }

    @Test
    void itShouldGetInstallmentTotalAndReturnInstallmentTotal() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setInstallmentTotal(90.90);
        assertTrue(transactionDetail.getInstallmentTotal() == 90.90);
    }

    @Test
    void itShouldGetInstallmentTotalAndNotReturnInstallmentTotal() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setInstallmentTotal(90.90);
        assertNotEquals(90.91, transactionDetail.getInstallmentTotal());
    }

    @Test
    void itShouldSetInstallmentTotal() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setInstallmentTotal(90.90);
        assertTrue(transactionDetail.getInstallmentTotal() == 90.90);
    }

    @Test
    void itShouldNotSetInstallmentTotal() {
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setInstallmentTotal(90.90);
        assertNotEquals(90.91, transactionDetail.getInstallmentTotal());
    }


    @Test
    void itShouldGetTrxIdAndReturnTrxId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Transaction transaction = new Transaction();
        transactionDetail.setTrxId(transaction);
        assertTrue(transactionDetail.getTrxId() == transaction);
    }

    @Test
    void itShouldGetTrxIdAndNotReturnTrxId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Transaction transaction = new Transaction();
        transactionDetail.setTrxId(transaction);
        assertNotEquals("dummy", transactionDetail.getTrxId());
    }

    @Test
    void itShouldSetTrxId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Transaction transaction = new Transaction();
        transactionDetail.setTrxId(transaction);
        assertTrue(transactionDetail.getTrxId() == transaction);
    }

    @Test
    void itShouldNotSetTrxId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Transaction transaction = new Transaction();
        transactionDetail.setTrxId(transaction);
        assertNotEquals("dummy", transactionDetail.getTrxId());
    }

    @Test
    void itShouldGetDisbursementIdAndReturnDisbursementId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Disbursement disbursement = new Disbursement();
        transactionDetail.setDisbursementId(disbursement);
        assertTrue(transactionDetail.getDisbursementId() == disbursement);
    }

    @Test
    void itShouldGetDisbursementIdAndNotReturnDisbursementId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Disbursement disbursement = new Disbursement();
        transactionDetail.setDisbursementId(disbursement);
        assertNotEquals("dummy", transactionDetail.getDisbursementId());
    }

    @Test
    void itShouldSetDisbursementId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Disbursement disbursement = new Disbursement();
        transactionDetail.setDisbursementId(disbursement);
        assertTrue(transactionDetail.getDisbursementId() == disbursement);
    }

    @Test
    void itShouldNotSetDisbursementId() {
        TransactionDetail transactionDetail = new TransactionDetail();
        Disbursement disbursement = new Disbursement();
        transactionDetail.setDisbursementId(disbursement);
        assertNotEquals("dummy", transactionDetail.getDisbursementId());
    }
}