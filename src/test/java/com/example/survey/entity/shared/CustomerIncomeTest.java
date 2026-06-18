package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerIncomeTest {

    @Test
    void itShouldGetCustomerIncomeIdAndReturnIncomeId() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerIncomeId("12345");
        assertTrue(customerIncome.getCustomerIncomeId() == "12345");
    }

    @Test
    void itShouldGetCustomerIncomeIdAndNotReturnIncomeId() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerIncomeId("12345");
        assertNotEquals("123456", customerIncome.getCustomerIncomeId());
    }

    @Test
    void itShouldSetCustomerIncomeId() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerIncomeId("12345");
        assertTrue(customerIncome.getCustomerIncomeId() == "12345");
    }

    @Test
    void itShouldNotSetCustomerIncomeId() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerIncomeId("12345");
        assertNotEquals("123456", customerIncome.getCustomerIncomeId());
    }

    @Test
    void itShouldGetCustomerSalaryAndReturnCustomerSalary() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerSalary(90.89);
        assertTrue(customerIncome.getCustomerSalary() == 90.89);
    }

    @Test
    void itShouldGetCustomerSalaryAndNotReturnCustomerSalary() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerSalary(90.89);
        assertNotEquals(90.88, customerIncome.getCustomerSalary());
    }

    @Test
    void itShouldSetCustomerSalary() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerSalary(90.89);
        assertTrue(customerIncome.getCustomerSalary() == 90.89);
    }

    @Test
    void itShouldNotSetCustomerSalary() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerSalary(90.89);
        assertNotEquals(90.88, customerIncome.getCustomerSalary());
    }

    @Test
    void itShouldGetCustomerBusinessTurnoverAndReturnCustomerBusinessTurnover() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerBusinessTurnover(90.90);
        assertTrue(customerIncome.getCustomerBusinessTurnover() == 90.90);
    }

    @Test
    void itShouldGetCustomerBusinessTurnoverAndNotReturnCustomerBusinessTurnover() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerBusinessTurnover(90.90);
        assertNotEquals(90.99, customerIncome.getCustomerBusinessTurnover());
    }

    @Test
    void itShouldSetCustomerBusinessTurnover() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerBusinessTurnover(90.90);
        assertTrue(customerIncome.getCustomerBusinessTurnover() == 90.90);
    }

    @Test
    void itShouldNotSetCustomerBusinessTurnover() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setCustomerBusinessTurnover(90.90);
        assertNotEquals(90.99, customerIncome.getCustomerBusinessTurnover());
    }

    @Test
    void itShouldGetOthersIncomeAndReturnOthersIncome() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setOthersIncome(90.90);
        assertTrue(customerIncome.getOthersIncome() == 90.90);
    }

    @Test
    void itShouldGetOthersIncomeAndNotReturnOthersIncome() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setOthersIncome(90.90);
        assertNotEquals(90.91, customerIncome.getOthersIncome());
    }

    @Test
    void itShouldSetOthersIncome() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setOthersIncome(90.90);
        assertTrue(customerIncome.getOthersIncome() == 90.90);
    }

    @Test
    void itShouldNotSetOthersIncome() {
        CustomerIncome customerIncome = new CustomerIncome();
        customerIncome.setOthersIncome(90.90);
        assertNotEquals(90.91, customerIncome.getOthersIncome());
    }
}