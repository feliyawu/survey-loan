package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoanTypeTest {

    @Test
    void itShouldGetLoanIdAndReturnLoanId() {
        LoanType loanType = new LoanType();
        loanType.setLoanId("12345");
        assertTrue(loanType.getLoanId() == "12345");
    }

    @Test
    void itShouldGetLoanIdAndNotReturnLoanId() {
        LoanType loanType = new LoanType();
        loanType.setLoanId("12345");
        assertNotEquals("1234", loanType.getLoanId());
    }

    @Test
    void itShouldGetLoanLimitAndReturnLoanLimit() {
        LoanType loanType = new LoanType();
        loanType.setLoanLimit(90.90);
        assertTrue(loanType.getLoanLimit() == 90.90);
    }

    @Test
    void itShouldGetLoanLimitAndNotReturnLoanLimit() {
        LoanType loanType = new LoanType();
        loanType.setLoanLimit(90.90);
        assertNotEquals(90.91, loanType.getLoanLimit());
    }

    @Test
    void itShouldSetLoanId() {
        LoanType loanType = new LoanType();
        loanType.setLoanId("12345");
        assertTrue(loanType.getLoanId() == "12345");
    }

    @Test
    void itShouldNotSetLoanId() {
        LoanType loanType = new LoanType();
        loanType.setLoanId("12345");
        assertNotEquals("1234", loanType.getLoanId());
    }

    @Test
    void itShouldSetLoanLimit() {
        LoanType loanType = new LoanType();
        loanType.setLoanLimit(90.90);
        assertTrue(loanType.getLoanLimit() == 90.90);
    }

    @Test
    void itShouldNotSetLoanLimit() {
        LoanType loanType = new LoanType();
        loanType.setLoanLimit(90.90);
        assertNotEquals(90.91, loanType.getLoanLimit());
    }
}