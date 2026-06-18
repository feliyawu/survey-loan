package com.example.survey.entity.shared;

import com.example.survey.entity.Transaction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerCostTest {

    @Test
    void itShouldGetCostIdAndReturnCostId() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setCostId("12345");
        assertTrue(customerCost.getCostId() == "12345");
    }

    @Test
    void itShouldGetCostIdAndNotReturnCostId() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setCostId("12345");
        assertNotEquals("123456", customerCost.getCostId());
    }

    @Test
    void itShouldSetCostId() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setCostId("12345");
        assertTrue(customerCost.getCostId() == "12345");
    }

    @Test
    void itShouldNotSetCostId() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setCostId("12345");
        assertNotEquals("123456", customerCost.getCostId());
    }

    @Test
    void itShouldGetOperationalCostNameAndReturnOperationalCostName() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostName("dummy");
        assertTrue(customerCost.getOperationalCostName() == "dummy");
    }

    @Test
    void itShouldGetOperationalCostNameAndNotReturnOperationalCostName() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostName("dummy");
        assertNotEquals("dummies", customerCost.getOperationalCostName());
    }

    @Test
    void itShouldSetOperationalCostName() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostName("dummy");
        assertTrue(customerCost.getOperationalCostName() == "dummy");
    }

    @Test
    void itShouldNotSetOperationalCostName() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostName("dummy");
        assertNotEquals("dummies", customerCost.getOperationalCostName());
    }

    @Test
    void itshouldGetOperationalCostAmountAndReturnOperationalCostAmount() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostAmount(67.09);
        assertTrue(customerCost.getOperationalCostAmount() == 67.09);
    }

    @Test
    void itshouldGetOperationalCostAmountAndNotReturnOperationalCostAmount() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostAmount(67.09);
        assertNotEquals(67.99, customerCost.getOperationalCostAmount());
    }

    @Test
    void itShouldSetOperationalCostAmount() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostAmount(67.09);
        assertTrue(customerCost.getOperationalCostAmount() == 67.09);
    }

    @Test
    void itShouldNotSetOperationalCostAmount() {
        CustomerCost customerCost = new CustomerCost();
        customerCost.setOperationalCostAmount(67.09);
        assertNotEquals(67.99, customerCost.getOperationalCostAmount());
    }

    @Test
    void itShouldGetTransactionAndReturnTransaction() {
        CustomerCost customerCost = new CustomerCost();
        Transaction transaction = new Transaction();
        customerCost.setTransaction(transaction);
        assertTrue(customerCost.getTransaction() == transaction);
    }

    @Test
    void itShouldGetTransactionAndNotReturnTransaction() {
        CustomerCost customerCost = new CustomerCost();
        Transaction transaction = new Transaction();
        customerCost.setTransaction(transaction);
        assertNotEquals("dummy", customerCost.getTransaction());
    }

    @Test
    void itShouldSetTransaction() {
        CustomerCost customerCost = new CustomerCost();
        Transaction transaction = new Transaction();
        customerCost.setTransaction(transaction);
        assertTrue(customerCost.getTransaction() == transaction);
    }

    @Test
    void itShouldNotSetTransaction() {
        CustomerCost customerCost = new CustomerCost();
        Transaction transaction = new Transaction();
        customerCost.setTransaction(transaction);
        assertNotEquals("dummy", customerCost.getTransaction());
    }
}