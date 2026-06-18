package com.example.survey.dto;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class CustomerDTOTest {

    @Test
    void itShouldGetCustomerIdAndReturnCustomerId() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId("12345");
        assertTrue(customerDTO.getCustomerId() == "12345");
    }

    @Test
    void itShouldGetCustomerIdAndNotReturnCustomerId() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId("12345");
        assertNotEquals("1234", customerDTO.getCustomerId());
    }

    @Test
    void itShouldSetCustomerId() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId("12345");
        assertTrue(customerDTO.getCustomerId() == "12345");
    }

    @Test
    void itShouldNotSetCustomerId() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId("12345");
        assertNotEquals("1234", customerDTO.getCustomerId());
    }

    @Test
    void itShouldGetNikAndReturnNik() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setNik("123456789");
        assertTrue(customerDTO.getNik() == "123456789");
    }

    @Test
    void itShouldGetNikAndNotReturnNik() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setNik("123456789");
        assertNotEquals("12345678", customerDTO.getNik());
    }

    @Test
    void itShouldSetNik() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setNik("123456789");
        assertTrue(customerDTO.getNik() == "123456789");
    }

    @Test
    void itShouldNotSetNik() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setNik("123456789");
        assertNotEquals("12345678", customerDTO.getNik());
    }

    @Test
    void itShouldGetEmailAndReturnEmail() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setEmail("dummy@gmail.com");
        assertTrue(customerDTO.getEmail() == "dummy@gmail.com");
    }

    @Test
    void itShouldGetEmailAndNotReturnEmail() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setEmail("dummy@gmail.com");
        assertNotEquals("dummy@mail.com", customerDTO.getEmail());
    }

    @Test
    void itShouldSetEmail() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setEmail("dummy@gmail.com");
        assertTrue(customerDTO.getEmail() == "dummy@gmail.com");
    }

    @Test
    void itShouldNotSetEmail() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setEmail("dummy@gmail.com");
        assertNotEquals("dummy@mail.com", customerDTO.getEmail());
    }

    @Test
    void itShouldGetFullNameAndReturnFullName() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFullName("dummy");
        assertTrue(customerDTO.getFullName() == "dummy");
    }

    @Test
    void itShouldGetFullNameAndNotReturnFullName() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFullName("dummy");
        assertNotEquals("dummies", customerDTO.getFullName());
    }

    @Test
    void itShouldSetFullName() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFullName("dummy");
        assertTrue(customerDTO.getFullName() == "dummy");
    }

    @Test
    void itShouldNotSetFullName() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setFullName("dummy");
        assertNotEquals("dummies", customerDTO.getFullName());
    }

    @Test
    void itShouldGetBirthPlaceAndReturnBirthPlace() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setBirthPlace("dummy");
        assertTrue(customerDTO.getBirthPlace() == "dummy");
    }

    @Test
    void itShouldGetBirthPlaceAndNotReturnBirthPlace() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setBirthPlace("dummy");
        assertNotEquals("dummies", customerDTO.getBirthPlace());
    }

    @Test
    void itShouldSetBirthPlace() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setBirthPlace("dummy");
        assertTrue(customerDTO.getBirthPlace() == "dummy");
    }

    @Test
    void itShouldNotSetBirthPlace() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setBirthPlace("dummy");
        assertNotEquals("dummies", customerDTO.getBirthPlace());
    }

    @Test
    void itShouldGetBirthDateAndReturnBirthDate() {
        CustomerDTO customerDTO = new CustomerDTO();
        Date date = new Date();
        customerDTO.setBirthDate(date);
        assertTrue(customerDTO.getBirthDate() == date);
    }

    @Test
    void itShouldGetBirthDateAndNotReturnBirthDate() {
        CustomerDTO customerDTO = new CustomerDTO();
        Date date = new Date();
        customerDTO.setBirthDate(date);
        assertNotEquals("2020-10-10", customerDTO.getBirthDate());
    }

    @Test
    void itShouldSetBirthDate() {
        CustomerDTO customerDTO = new CustomerDTO();
        Date date = new Date();
        customerDTO.setBirthDate(date);
        assertTrue(customerDTO.getBirthDate() == date);
    }

    @Test
    void itShouldNotSetBirthDate() {
        CustomerDTO customerDTO = new CustomerDTO();
        Date date = new Date();
        customerDTO.setBirthDate(date);
        assertNotEquals("2020-10-10", customerDTO.getBirthDate());
    }

    @Test
    void itShouldGetGenderAndReturnGender() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setGender("dummy");
        assertTrue(customerDTO.getGender() == "dummy");
    }

    @Test
    void itShouldGetGenderAndNotReturnGender() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setGender("dummy");
        assertNotEquals("dummies", customerDTO.getGender());
    }

    @Test
    void itShouldSetGender() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setGender("dummy");
        assertTrue(customerDTO.getGender() == "dummy");
    }

    @Test
    void itShouldNotSetGender() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setGender("dummy");
        assertNotEquals("dummies", customerDTO.getGender());
    }

    @Test
    void itShouldGetMaritalStatusAndReturnMaritalStatus() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setMaritalStatus("dummy");
        assertTrue(customerDTO.getMaritalStatus() == "dummy");
    }

    @Test
    void itShouldGetMaritalStatusAndNotReturnMaritalStatus() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setMaritalStatus("dummy");
        assertNotEquals("dummies", customerDTO.getMaritalStatus());
    }

    @Test
    void itShouldSetMaritalStatus() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setMaritalStatus("dummy");
        assertTrue(customerDTO.getMaritalStatus() == "dummy");
    }

    @Test
    void itShouldNotSetMaritalStatus() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setMaritalStatus("dummy");
        assertNotEquals("dummies", customerDTO.getMaritalStatus());
    }

    @Test
    void itShouldGetReligionAndReturnReligion() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setReligion("dummy");
        assertTrue(customerDTO.getReligion() == "dummy");
    }

    @Test
    void itShouldGetReligionAndNotReturnReligion() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setReligion("dummy");
        assertNotEquals("dummies", customerDTO.getReligion());
    }

    @Test
    void itShouldSetReligion() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setReligion("dummy");
        assertTrue(customerDTO.getReligion() == "dummy");
    }

    @Test
    void itShouldNotSetReligion() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setReligion("dummy");
        assertNotEquals("dummies", customerDTO.getReligion());
    }

    @Test
    void itShouldGetPhoneNumberAndReturnPhoneNumber() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPhoneNumber("12345");
        assertTrue(customerDTO.getPhoneNumber() == "12345");
    }

    @Test
    void itShouldGetPhoneNumberAndNotReturnPhoneNumber() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPhoneNumber("12345");
        assertNotEquals("1234", customerDTO.getPhoneNumber());
    }

    @Test
    void itShouldSetPhoneNumber() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPhoneNumber("12345");
        assertTrue(customerDTO.getPhoneNumber() == "12345");
    }

    @Test
    void itShouldNotSetPhoneNumber() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPhoneNumber("12345");
        assertNotEquals("1234", customerDTO.getPhoneNumber());
    }

    @Test
    void itShouldGetAddressAndReturnAddress() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setAddress("dummy");
        assertTrue(customerDTO.getAddress() == "dummy");
    }

    @Test
    void itShouldGetAddressAndNotReturnAddress() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setAddress("dummy");
        assertNotEquals("dummies", customerDTO.getAddress());
    }

    @Test
    void itShouldSetAddress() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setAddress("dummy");
        assertTrue(customerDTO.getAddress() == "dummy");
    }

    @Test
    void itShouldNotSetAddress() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setAddress("dummy");
        assertNotEquals("dummies", customerDTO.getAddress());
    }

    @Test
    void itShouldGetRtAndReturnRt() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRt("dummy");
        assertTrue(customerDTO.getRt() == "dummy");
    }

    @Test
    void itShouldGetRtAndNotReturnRt() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRt("dummy");
        assertNotEquals("dummies", customerDTO.getRt());
    }

    @Test
    void itShouldSetRt() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRt("dummy");
        assertTrue(customerDTO.getRt() == "dummy");
    }

    @Test
    void itShouldNotSetRt() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRt("dummy");
        assertNotEquals("dummies", customerDTO.getRt());
    }

    @Test
    void itShouldGetRwAndReturnRw() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRw("dummy");
        assertTrue(customerDTO.getRw() == "dummy");
    }

    @Test
    void itShouldGetRwAndNotReturnRw() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRw("dummy");
        assertNotEquals("dummies", customerDTO.getRw());
    }

    @Test
    void itShouldSetRw() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRw("dummy");
        assertTrue(customerDTO.getRw() == "dummy");
    }

    @Test
    void itShouldNotSetRw() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setRw("dummy");
        assertNotEquals("dummies", customerDTO.getRw());
    }

    @Test
    void itShouldGetWardAndReturnWard() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setWard("dummy");
        assertTrue(customerDTO.getWard() == "dummy");
    }

    @Test
    void itShouldGetWardAndNotReturnWard() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setWard("dummy");
        assertNotEquals("dummies", customerDTO.getWard());
    }

    @Test
    void itShouldSetWard() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setWard("dummy");
        assertTrue(customerDTO.getWard() == "dummy");
    }

    @Test
    void itShouldNotSetWard() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setWard("dummy");
        assertNotEquals("dummies", customerDTO.getWard());
    }

    @Test
    void itShouldGetDistrictAndReturnDistrict() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setDistrict("dummy");
        assertTrue(customerDTO.getDistrict() == "dummy");
    }

    @Test
    void itShouldGetDistrictAndNotReturnDistrict() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setDistrict("dummy");
        assertNotEquals("dummies", customerDTO.getDistrict());
    }

    @Test
    void itShouldSetDistrict() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setDistrict("dummy");
        assertTrue(customerDTO.getDistrict() == "dummy");
    }

    @Test
    void itShouldNotSetDistrict() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setDistrict("dummy");
        assertNotEquals("dummies", customerDTO.getDistrict());
    }

    @Test
    void itShouldGetCityAndReturnCity() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCity("dummy");
        assertTrue(customerDTO.getCity() == "dummy");
    }

    @Test
    void itShouldGetCityAndNotReturnCity() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCity("dummy");
        assertNotEquals( "dummies", customerDTO.getCity());
    }

    @Test
    void itShouldSetCity() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCity("dummy");
        assertTrue(customerDTO.getCity() == "dummy");
    }

    @Test
    void itShouldNotSetCity() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCity("dummy");
        assertNotEquals( "dummies", customerDTO.getCity());
    }

    @Test
    void itShouldGetProvinceAndReturnProvince() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setProvince("dummy");
        assertTrue(customerDTO.getProvince() == "dummy");
    }

    @Test
    void itShouldGetProvinceAndNotReturnProvince() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setProvince("dummy");
        assertNotEquals("dummies", customerDTO.getProvince());
    }

    @Test
    void itShouldSetProvince() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setProvince("dummy");
        assertTrue(customerDTO.getProvince() == "dummy");
    }

    @Test
    void itShouldNotSetProvince() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setProvince("dummy");
        assertNotEquals("dummies", customerDTO.getProvince());
    }

    @Test
    void itShouldGetPostalCodeAndReturnPostalCode() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPostalCode("dummy");
        assertTrue(customerDTO.getPostalCode() == "dummy");
    }

    @Test
    void itShouldGetPostalCodeAndNotReturnPostalCode() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPostalCode("dummy");
        assertNotEquals("dummies", customerDTO.getPostalCode());
    }

    @Test
    void itShouldSetPostalCode() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPostalCode("dummy");
        assertTrue(customerDTO.getPostalCode() == "dummy");
    }

    @Test
    void itShouldNotSetPostalCode() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setPostalCode("dummy");
        assertNotEquals("dummies", customerDTO.getPostalCode());
    }

    @Test
    void itShouldGetOccupationTypeAndReturnOccupationType() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setOccupationType("dummy");
        assertTrue(customerDTO.getOccupationType() == "dummy");
    }

    @Test
    void itShouldGetOccupationTypeAndNotReturnOccupationType() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setOccupationType("dummy");
        assertNotEquals("dummies", customerDTO.getOccupationType());
    }

    @Test
    void itShouldSetOccupationType() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setOccupationType("dummy");
        assertTrue(customerDTO.getOccupationType() == "dummy");
    }

    @Test
    void itShouldNotSetOccupationType() {
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setOccupationType("dummy");
        assertNotEquals("dummies", customerDTO.getOccupationType());
    }
}