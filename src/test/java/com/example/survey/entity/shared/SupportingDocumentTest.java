package com.example.survey.entity.shared;

import com.example.survey.entity.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SupportingDocumentTest {

    @Test
    void itShouldGetIdAndReturnId() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setId("12345");
        assertTrue(supportingDocument.getId() == "12345");
    }

    @Test
    void itShouldGetIdAndNotReturnId() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setId("12345");
        assertNotEquals("1234", supportingDocument.getId());
    }

    @Test
    void itShouldSetId() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setId("12345");
        assertTrue(supportingDocument.getId() == "12345");
    }

    @Test
    void itShouldNotSetId() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setId("12345");
        assertNotEquals("1234", supportingDocument.getId());
    }

    @Test
    void itShouldGetNameAndReturnName() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setName("dummy");
        assertTrue(supportingDocument.getName() == "dummy");
    }

    @Test
    void itShouldGetNameAndNotReturnName() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setName("dummy");
        assertNotEquals("dummies", supportingDocument.getName());
    }

    @Test
    void itShouldSetName() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setName("dummy");
        assertTrue(supportingDocument.getName() == "dummy");
    }

    @Test
    void itShouldNotSetName() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setName("dummy");
        assertNotEquals("dummies", supportingDocument.getName());
    }

    @Test
    void itShouldGetContentTypeAndReturnContentType() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setContentType("dummy");
        assertTrue(supportingDocument.getContentType() == "dummy");
    }

    @Test
    void itShouldGetContentTypeAndNotReturnContentType() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setContentType("dummy");
        assertNotEquals("dummies",supportingDocument.getContentType());
    }

    @Test
    void itShouldSetContentType() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setContentType("dummy");
        assertTrue(supportingDocument.getContentType() == "dummy");
    }

    @Test
    void itShouldNotSetContentType() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setContentType("dummy");
        assertNotEquals("dummies",supportingDocument.getContentType());
    }

    @Test
    void itShouldGetPathAndReturnPath() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setPath("dummy");
        assertTrue(supportingDocument.getPath() == "dummy");
    }

    @Test
    void itShouldGetPathAndNotReturnPath() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setPath("dummy");
        assertNotEquals("dummies", supportingDocument.getPath());
    }

    @Test
    void itShouldSetPath() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setPath("dummy");
        assertTrue(supportingDocument.getPath() == "dummy");
    }

    @Test
    void itShouldNotSetPath() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setPath("dummy");
        assertNotEquals("dummies", supportingDocument.getPath());
    }

    @Test
    void itShouldGetSizeAndReturnSize() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setSize(900);
        assertTrue(supportingDocument.getSize() == 900);
    }

    @Test
    void itShouldGetSizeAndNotReturnSize() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setSize(900);
        assertNotEquals(901, supportingDocument.getSize());
    }

    @Test
    void itShouldSetSize() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setSize(900);
        assertTrue(supportingDocument.getSize() == 900);
    }

    @Test
    void itShouldNotSetSize() {
        SupportingDocument supportingDocument = new SupportingDocument();
        supportingDocument.setSize(900);
        assertNotEquals(901, supportingDocument.getSize());
    }

    @Test
    void itShouldGetCustomerAndReturnCustomer() {
        SupportingDocument supportingDocument = new SupportingDocument();
        Customer customer = new Customer();
        supportingDocument.setCustomer(customer);
        assertTrue(supportingDocument.getCustomer() == customer);
    }

    @Test
    void itShouldGetCustomerAndNotReturnCustomer() {
        SupportingDocument supportingDocument = new SupportingDocument();
        Customer customer = new Customer();
        supportingDocument.setCustomer(customer);
        assertNotEquals("dummy", supportingDocument.getCustomer());
    }

    @Test
    void itShouldSetCustomer() {
        SupportingDocument supportingDocument = new SupportingDocument();
        Customer customer = new Customer();
        supportingDocument.setCustomer(customer);
        assertTrue(supportingDocument.getCustomer() == customer);
    }

    @Test
    void itShouldNotSetCustomer() {
        SupportingDocument supportingDocument = new SupportingDocument();
        Customer customer = new Customer();
        supportingDocument.setCustomer(customer);
        assertNotEquals("dummy", supportingDocument.getCustomer());
    }
}