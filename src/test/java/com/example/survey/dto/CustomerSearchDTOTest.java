package com.example.survey.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerSearchDTOTest {

    @Test
    void itShouldGetSearchByNikAndReturnSearchByNik() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByNik("dummy");
        assertTrue(customerSearchDTO.getSearchByNik() == "dummy");
    }

    @Test
    void itShouldGetSearchByNikAndNotReturnSearchByNik() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByNik("dummy");
        assertNotEquals("dummies", customerSearchDTO.getSearchByNik());
    }

    @Test
    void itShouldSetSearchByNik() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByNik("dummy");
        assertTrue(customerSearchDTO.getSearchByNik() == "dummy");
    }

    @Test
    void itShouldNotSetSearchByNik() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByNik("dummy");
        assertNotEquals("dummies", customerSearchDTO.getSearchByNik());
    }

    @Test
    void itShouldGetSearchByFullNameAndReturnSearchByFullName() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByFullName("dummy");
        assertTrue(customerSearchDTO.getSearchByFullName() == "dummy");
    }

    @Test
    void itShouldGetSearchByFullNameAndNotReturnSearchByFullName() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByFullName("dummy");
        assertNotEquals("dummies", customerSearchDTO.getSearchByFullName());
    }

    @Test
    void itShouldSetSearchByFullName() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByFullName("dummy");
        assertTrue(customerSearchDTO.getSearchByFullName() == "dummy");
    }

    @Test
    void itShouldNotSetSearchByFullName() {
        CustomerSearchDTO customerSearchDTO = new CustomerSearchDTO();
        customerSearchDTO.setSearchByFullName("dummy");
        assertNotEquals("dummies", customerSearchDTO.getSearchByFullName());
    }
}