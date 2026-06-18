package com.example.survey.entity;

import com.example.survey.entity.shared.CustomerIncome;
import com.example.survey.entity.shared.ELoanStatus;
import com.example.survey.entity.shared.Guarantee;
import com.example.survey.entity.shared.Interest;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static com.example.survey.entity.shared.ELoanStatus.APPROVED;
import static com.example.survey.entity.shared.ELoanStatus.REJECTED;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransactionTest {

    @Test
    void itShouldGetTrxIdAndReturnTrxId() {
        Transaction transaction = new Transaction();
        transaction.setTrxId("1234");
        assertTrue(transaction.getTrxId() == "1234");
    }

    @Test
    void itShouldGetTrxIdAndNotReturnTrxId() {
        Transaction transaction = new Transaction();
        transaction.setTrxId("1234");
        assertNotEquals("12345", transaction.getTrxId());
    }

    @Test
    void itShouldGetTrxDateAndReturnTrxDate() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setTrxDate(date);
        assertTrue(transaction.getTrxDate() == date);
    }

    @Test
    void itShouldGetTrxDateAndNotReturnTrxDate() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setTrxDate(date);
        assertNotEquals("2022-10-10", transaction.getTrxDate());
    }

    @Test
    void itShouldGetNominalCreditAndReturnNominalCredit() {
        Transaction transaction = new Transaction();
        transaction.setNominalCredit(890.09);
        assertTrue(transaction.getNominalCredit() == 890.09);
    }

    @Test
    void itShouldGetNominalCreditAndNotReturnNominalCredit() {
        Transaction transaction = new Transaction();
        transaction.setNominalCredit(890.09);
        assertNotEquals(890.99, transaction.getNominalCredit());
    }

    @Test
    void itShouldGetTrxStatusAndReturnTrxStatus() {
        Transaction transaction = new Transaction();
        ELoanStatus eLoanStatus = APPROVED;
        transaction.setTrxStatus(eLoanStatus);
        assertTrue(transaction.getTrxStatus() == eLoanStatus);
    }

    @Test
    void itShouldGetTrxStatusAndNotReturnTrxStatus() {
        Transaction transaction = new Transaction();
        ELoanStatus eLoanStatus = APPROVED;
        transaction.setTrxStatus(eLoanStatus);
        assertNotEquals(REJECTED, transaction.getTrxStatus());
    }

    @Test
    void itShouldGetCustomerIdAndReturnCustomerId() {
        Transaction transaction = new Transaction();
        Customer customer = new Customer();
        transaction.setCustomerId(customer);
        assertTrue(transaction.getCustomerId() == customer);
    }

    @Test
    void itShouldGetCustomerIdAndNotReturnCustomerId() {
        Transaction transaction = new Transaction();
        Customer customer = new Customer();
        transaction.setCustomerId(customer);
        assertNotEquals("dummy", transaction.getCustomerId());
    }

    @Test
    void itShouldGetInterestIdAndReturnInterestId() {
        Transaction transaction = new Transaction();
        Interest interest = new Interest();
        transaction.setInterestId(interest);
        assertTrue(transaction.getInterestId() == interest);
    }

    @Test
    void itShouldGetInterestIdAndNotReturnInterestId() {
        Transaction transaction = new Transaction();
        Interest interest = new Interest();
        transaction.setInterestId(interest);
        assertNotEquals("dummy", transaction.getInterestId());
    }

    @Test
    void itShouldGetDescriptionAndReturnDescription() {
        Transaction transaction = new Transaction();
        transaction.setDescription("dummy");
        assertTrue(transaction.getDescription() == "dummy");
    }

    @Test
    void itShouldGetDescriptionAndNotReturnDescription() {
        Transaction transaction = new Transaction();
        transaction.setDescription("dummy");
        assertNotEquals("dummies", transaction.getDescription());
    }

    @Test
    void itShouldGetIsDeleteAndReturnIsDelete() {
        Transaction transaction = new Transaction();
        transaction.setIsDelete(true);
        assertTrue(transaction.getIsDelete() == true);
    }

    @Test
    void itShouldGetIsDeleteAndNotReturnIsDelete() {
        Transaction transaction = new Transaction();
        transaction.setIsDelete(true);
        assertNotEquals(false, transaction.getIsDelete());
    }

    @Test
    void itShouldGetIsSurveyAndReturnIsSurvey() {
        Transaction transaction = new Transaction();
        transaction.setIsSurvey(true);
        assertTrue(transaction.getIsSurvey() == true);
    }

    @Test
    void itShouldGetIsSurveyAndNotReturnIsSurvey() {
        Transaction transaction = new Transaction();
        transaction.setIsSurvey(true);
        assertNotEquals(false, transaction.getIsSurvey());
    }

    @Test
    void itShouldGetGuaranteeIdAndReturnGuaranteeId() {
        Transaction transaction = new Transaction();
        Guarantee guarantee = new Guarantee();
        transaction.setGuaranteeId(guarantee);
        assertTrue(transaction.getGuaranteeId() == guarantee);
    }

    @Test
    void itShouldGetGuaranteeIdAndNotReturnGuaranteeId() {
        Transaction transaction = new Transaction();
        Guarantee guarantee = new Guarantee();
        transaction.setGuaranteeId(guarantee);
        assertNotEquals("dummy", transaction.getGuaranteeId());
    }

    @Test
    void itShouldGetCustomerIncomeIdAndReturnCustomerIncomeId() {
        Transaction transaction = new Transaction();
        CustomerIncome customerIncome = new CustomerIncome();
        transaction.setCustomerIncomeId(customerIncome);
        assertTrue(transaction.getCustomerIncomeId() == customerIncome);
    }

    @Test
    void itShouldGetCustomerIncomeIdAndNotReturnCustomerIncomeId() {
        Transaction transaction = new Transaction();
        CustomerIncome customerIncome = new CustomerIncome();
        transaction.setCustomerIncomeId(customerIncome);
        assertNotEquals("dummy", transaction.getCustomerIncomeId());
    }

    @Test
    void itShouldGetFirstApprovedByAndReturnFirstApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedBy("dummy");
        assertTrue(transaction.getFirstApprovedBy() == "dummy");
    }

    @Test
    void itShouldGetFirstApprovedByAndNotReturnFirstApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedBy("dummy");
        assertNotEquals("dummies", transaction.getFirstApprovedBy());
    }

    @Test
    void itShouldGetFirstApprovedAtAndReturnFirstApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedAt(date);
        assertTrue(transaction.getFirstApprovedAt() == date);
    }

    @Test
    void itShouldGetFirstApprovedAtAndNotReturnFirstApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertNotEquals("2022-10-10", transaction.getFirstApprovedAt());
    }

    @Test
    void itShouldGetSecondApprovedByAndReturnSecondApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedBy("dummy");
        assertTrue(transaction.getSecondApprovedBy() == "dummy");
    }

    @Test
    void itShouldGetSecondApprovedByAndNotReturnSecondApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedBy("dummy");
        assertNotEquals("dummies", transaction.getSecondApprovedBy());
    }

    @Test
    void itShouldGetSecondApprovedAtAndReturnSecondApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertTrue(transaction.getSecondApprovedAt() == date);
    }

    @Test
    void itShouldGetSecondApprovedAtAndNotReturnSecondApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertNotEquals("2020-10-10", transaction.getSecondApprovedAt());
    }

    @Test
    void itShouldGetRejectedByAndReturnRejectedBy() {
        Transaction transaction = new Transaction();
        transaction.setRejectedBy("dummy");
        assertTrue(transaction.getRejectedBy() == "dummy");
    }

    @Test
    void itShouldGetRejectedByAndNotReturnRejectedBy() {
        Transaction transaction = new Transaction();
        transaction.setRejectedBy("dummy");
        assertNotEquals("dummies", transaction.getRejectedBy());
    }

    @Test
    void itShouldGetRejectedAtAndReturnRejectedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setRejectedAt(date);
        assertTrue(transaction.getRejectedAt() == date);
    }

    @Test
    void itShouldGetRejectedAtAndNotReturnRejectedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setRejectedAt(date);
        assertNotEquals("2020-10-10", transaction.getRejectedAt());
    }

    @Test
    void itShouldGetReasonAndReturnReason() {
        Transaction transaction = new Transaction();
        transaction.setReason("dummy");
        assertTrue(transaction.getReason() == "dummy");
    }

    @Test
    void itShouldGetReasonAndNotReturnReason() {
        Transaction transaction = new Transaction();
        transaction.setReason("dummy");
        assertNotEquals("dummies", transaction.getReason());
    }

    @Test
    void itShouldSetTrxId() {
        Transaction transaction = new Transaction();
        transaction.setTrxId("1234");
        assertTrue(transaction.getTrxId() == "1234");
    }

    @Test
    void itShouldNotSetTrxId() {
        Transaction transaction = new Transaction();
        transaction.setTrxId("1234");
        assertNotEquals("12345", transaction.getTrxId());
    }

    @Test
    void itShouldsetTrxDate() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setTrxDate(date);
        assertTrue(transaction.getTrxDate() == date);
    }

    @Test
    void itShouldNotsetTrxDate() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setTrxDate(date);
        assertNotEquals("2022-10-10", transaction.getTrxDate());
    }

    @Test
    void itShouldSetNominalCredit() {
        Transaction transaction = new Transaction();
        transaction.setNominalCredit(890.09);
        assertTrue(transaction.getNominalCredit() == 890.09);
    }

    @Test
    void itShouldNotSetNominalCredit() {
        Transaction transaction = new Transaction();
        transaction.setNominalCredit(890.09);
        assertNotEquals(890.99, transaction.getNominalCredit());
    }

    @Test
    void itShouldSetTrxStatus() {
        Transaction transaction = new Transaction();
        ELoanStatus eLoanStatus = APPROVED;
        transaction.setTrxStatus(eLoanStatus);
        assertTrue(transaction.getTrxStatus() == eLoanStatus);
    }

    @Test
    void itShouldNotSetTrxStatus() {
        Transaction transaction = new Transaction();
        ELoanStatus eLoanStatus = APPROVED;
        transaction.setTrxStatus(eLoanStatus);
        assertNotEquals(REJECTED, transaction.getTrxStatus());
    }

    @Test
    void itShouldSetCustomerId() {
        Transaction transaction = new Transaction();
        Customer customer = new Customer();
        transaction.setCustomerId(customer);
        assertTrue(transaction.getCustomerId() == customer);
    }

    @Test
    void itShouldNotSetCustomerId() {
        Transaction transaction = new Transaction();
        Customer customer = new Customer();
        transaction.setCustomerId(customer);
        assertNotEquals("dummy", transaction.getCustomerId());
    }

    @Test
    void itShouldSetInterestId() {
        Transaction transaction = new Transaction();
        Interest interest = new Interest();
        transaction.setInterestId(interest);
        assertTrue(transaction.getInterestId() == interest);
    }

    @Test
    void itShouldNotSetInterestId() {
        Transaction transaction = new Transaction();
        Interest interest = new Interest();
        transaction.setInterestId(interest);
        assertNotEquals("dummy", transaction.getInterestId());
    }

    @Test
    void itShouldSetDescription() {
        Transaction transaction = new Transaction();
        transaction.setDescription("dummy");
        assertTrue(transaction.getDescription() == "dummy");
    }

    @Test
    void itShouldNotSetDescription() {
        Transaction transaction = new Transaction();
        transaction.setDescription("dummy");
        assertNotEquals("dummies", transaction.getDescription());
    }

    @Test
    void itShouldSetIsDelete() {
        Transaction transaction = new Transaction();
        transaction.setIsDelete(true);
        assertTrue(transaction.getIsDelete() == true);
    }

    @Test
    void itShouldNotSetIsDelete() {
        Transaction transaction = new Transaction();
        transaction.setIsDelete(true);
        assertNotEquals(false, transaction.getIsDelete());
    }

    @Test
    void itShouldSetIsSurvey() {
        Transaction transaction = new Transaction();
        transaction.setIsSurvey(true);
        assertTrue(transaction.getIsSurvey() == true);
    }

    @Test
    void itShouldNotSetIsSurvey() {
        Transaction transaction = new Transaction();
        transaction.setIsSurvey(true);
        assertNotEquals(false, transaction.getIsSurvey());
    }

    @Test
    void itShouldSetGuaranteeId() {
        Transaction transaction = new Transaction();
        Guarantee guarantee = new Guarantee();
        transaction.setGuaranteeId(guarantee);
        assertTrue(transaction.getGuaranteeId() == guarantee);
    }

    @Test
    void itShouldNotSetGuaranteeId() {
        Transaction transaction = new Transaction();
        Guarantee guarantee = new Guarantee();
        transaction.setGuaranteeId(guarantee);
        assertNotEquals("dummy", transaction.getGuaranteeId());
    }

    @Test
    void itShouldSetCustomerIncomeId() {
        Transaction transaction = new Transaction();
        CustomerIncome customerIncome = new CustomerIncome();
        transaction.setCustomerIncomeId(customerIncome);
        assertTrue(transaction.getCustomerIncomeId() == customerIncome);
    }

    @Test
    void itShouldNotSetCustomerIncomeId() {
        Transaction transaction = new Transaction();
        CustomerIncome customerIncome = new CustomerIncome();
        transaction.setCustomerIncomeId(customerIncome);
        assertNotEquals("dummy", transaction.getCustomerIncomeId());
    }

    @Test
    void itShouldSetFirstApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedBy("dummy");
        assertTrue(transaction.getFirstApprovedBy() == "dummy");
    }

    @Test
    void itShouldNotSetFirstApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedBy("dummy");
        assertNotEquals("dummies", transaction.getFirstApprovedBy());
    }

    @Test
    void itShouldSetFirstApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setFirstApprovedAt(date);
        assertTrue(transaction.getFirstApprovedAt() == date);
    }

    @Test
    void itShouldNotSetFirstApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertNotEquals("2022-10-10", transaction.getFirstApprovedAt());
    }

    @Test
    void itShouldSetSecondApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedBy("dummy");
        assertTrue(transaction.getSecondApprovedBy() == "dummy");
    }

    @Test
    void itShouldNotSetSecondApprovedBy() {
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedBy("dummy");
        assertNotEquals("dummies", transaction.getSecondApprovedBy());
    }

    @Test
    void itShouldSetSecondApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertTrue(transaction.getSecondApprovedAt() == date);
    }

    @Test
    void itShouldNotSetSecondApprovedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setSecondApprovedAt(date);
        assertNotEquals("2020-10-10", transaction.getSecondApprovedAt());
    }

    @Test
    void itShouldSetRejectedBy() {
        Transaction transaction = new Transaction();
        transaction.setRejectedBy("dummy");
        assertTrue(transaction.getRejectedBy() == "dummy");
    }

    @Test
    void itShouldNotSetRejectedBy() {
        Transaction transaction = new Transaction();
        transaction.setRejectedBy("dummy");
        assertNotEquals("dummies", transaction.getRejectedBy());
    }

    @Test
    void itShouldSetRejectedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setRejectedAt(date);
        assertTrue(transaction.getRejectedAt() == date);
    }

    @Test
    void itShouldNotSetRejectedAt() {
        Date date = new Date();
        Transaction transaction = new Transaction();
        transaction.setRejectedAt(date);
        assertNotEquals("2020-10-10", transaction.getRejectedAt());
    }

    @Test
    void itShouldSetReason() {
        Transaction transaction = new Transaction();
        transaction.setReason("dummy");
        assertTrue(transaction.getReason() == "dummy");
    }

    @Test
    void itShouldNotSetReason() {
        Transaction transaction = new Transaction();
        transaction.setReason("dummy");
        assertNotEquals("dummies", transaction.getReason());
    }
}