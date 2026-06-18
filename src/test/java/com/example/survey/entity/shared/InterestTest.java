package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterestTest {

    @Test
    void itShouldGetInterestIdAndReturnInterestId() {
        Interest interest = new Interest();
        interest.setInterestId("12345");
        assertTrue(interest.getInterestId() == "12345");
    }

    @Test
    void itShouldGetInterestIdAndNotReturnInterestId() {
        Interest interest = new Interest();
        interest.setInterestId("12345");
        assertNotEquals("1234", interest.getInterestId());
    }

    @Test
    void itShouldGetInterestAndReturnInterest() {
        Interest interest = new Interest();
        interest.setInterest(90.90);
        assertTrue(interest.getInterest() == 90.90);
    }

    @Test
    void itShouldGetInterestAndNotReturnInterest() {
        Interest interest = new Interest();
        interest.setInterest(90.90);
        assertNotEquals(90.91, interest.getInterest());
    }

    @Test
    void itShouldGetLoanIdAndReturnLoanId() {
        Interest interest = new Interest();
        LoanType loanType = new LoanType();
        interest.setLoanId(loanType);
        assertTrue(interest.getLoanId() == loanType);
    }

    @Test
    void itShouldGetLoanIdAndNotReturnLoanId() {
        Interest interest = new Interest();
        LoanType loanType = new LoanType();
        interest.setLoanId(loanType);
        assertNotEquals("dummy", interest.getLoanId());
    }

    @Test
    void itShouldGetInstallmentIdAndReturnInstallmentId() {
        Interest interest = new Interest();
        InstallmentType installmentType = new InstallmentType();
        interest.setInstallmentId(installmentType);
        assertTrue(interest.getInstallmentId() == installmentType);
    }

    @Test
    void itShouldGetInstallmentIdAndNotReturnInstallmentId() {
        Interest interest = new Interest();
        InstallmentType installmentType = new InstallmentType();
        interest.setInstallmentId(installmentType);
        assertNotEquals("dummy", interest.getInstallmentId());
    }

    @Test
    void itShouldGetTimeIdAndReturnTimeId() {
        Interest interest = new Interest();
        Time time = new Time();
        interest.setTimeId(time);
        assertTrue(interest.getTimeId() == time);
    }

    @Test
    void itShouldGetTimeIdAndNotReturnTimeId() {
        Interest interest = new Interest();
        Time time = new Time();
        interest.setTimeId(time);
        assertNotEquals("dummy", interest.getTimeId());
    }

    @Test
    void itShouldSetInterestId() {
        Interest interest = new Interest();
        interest.setInterestId("12345");
        assertTrue(interest.getInterestId() == "12345");
    }

    @Test
    void itShouldNotSetInterestId() {
        Interest interest = new Interest();
        interest.setInterestId("12345");
        assertNotEquals("1234", interest.getInterestId());
    }

    @Test
    void itShouldSetInterest() {
        Interest interest = new Interest();
        interest.setInterest(90.90);
        assertTrue(interest.getInterest() == 90.90);
    }

    @Test
    void itShouldNotSetInterest() {
        Interest interest = new Interest();
        interest.setInterest(90.90);
        assertNotEquals(90.91, interest.getInterest());
    }

    @Test
    void itShouldSetLoanId() {
        Interest interest = new Interest();
        LoanType loanType = new LoanType();
        interest.setLoanId(loanType);
        assertTrue(interest.getLoanId() == loanType);
    }

    @Test
    void itShouldNotSetLoanId() {
        Interest interest = new Interest();
        LoanType loanType = new LoanType();
        interest.setLoanId(loanType);
        assertNotEquals("dummy", interest.getLoanId());
    }

    @Test
    void itShouldSetInstallmentId() {
        Interest interest = new Interest();
        InstallmentType installmentType = new InstallmentType();
        interest.setInstallmentId(installmentType);
        assertTrue(interest.getInstallmentId() == installmentType);
    }

    @Test
    void itShouldNotSetInstallmentId() {
        Interest interest = new Interest();
        InstallmentType installmentType = new InstallmentType();
        interest.setInstallmentId(installmentType);
        assertNotEquals("dummy", interest.getInstallmentId());
    }

    @Test
    void itShouldSetTimeId() {
        Interest interest = new Interest();
        Time time = new Time();
        interest.setTimeId(time);
        assertTrue(interest.getTimeId() == time);
    }

    @Test
    void itShouldNotSetTimeId() {
        Interest interest = new Interest();
        Time time = new Time();
        interest.setTimeId(time);
        assertNotEquals("dummy", interest.getTimeId());
    }
}