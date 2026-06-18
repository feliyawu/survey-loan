package com.example.survey.entity;

import com.example.survey.entity.shared.Occupation;
import com.example.survey.entity.shared.SupportingDocument;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerTest {

    @Test
    void itShouldGetCustomerIdAndReturnCustomerId() {
        Customer customer = new Customer();
        customer.setCustomerId("12345");
        assertTrue(customer.getCustomerId() == "12345");
    }

    @Test
    void itShouldGetCustomerIdAndNotReturnCustomerId() {
        Customer customer = new Customer();
        customer.setCustomerId("12345");
        assertNotEquals("1234", customer.getCustomerId());
    }

    @Test
    void itShouldGetNikAndReturnNik() {
        Customer customer = new Customer();
        customer.setNik("123456789");
        assertTrue(customer.getNik() == "123456789");
    }

    @Test
    void itShouldGetNikAndNotReturnNik() {
        Customer customer = new Customer();
        customer.setNik("123456789");
        assertNotEquals("12345678", customer.getNik());
    }

    @Test
    void itShouldGetEmailAndReturnEmail() {
        Customer customer = new Customer();
        customer.setEmail("dummy@gmail.com");
        assertTrue(customer.getEmail() == "dummy@gmail.com");
    }

    @Test
    void itShouldGetEmailAndNotReturnEmail() {
        Customer customer = new Customer();
        customer.setEmail("dummy@gmail.com");
        assertNotEquals("dummies@gmail.com", customer.getEmail());
    }

    @Test
    void itShouldGetFullNameAndReturnFullName() {
        Customer customer = new Customer();
        customer.setFullName("dummy");
        assertTrue(customer.getFullName() == "dummy");
    }

    @Test
    void itShouldGetFullNameAndNotReturnFullName() {
        Customer customer = new Customer();
        customer.setFullName("dummy");
        assertNotEquals("dummies", customer.getFullName());
    }

    @Test
    void itShouldGetBirthPlaceAndReturnBirthPlace() {
        Customer customer = new Customer();
        customer.setBirthPlace("bogor");
        assertTrue(customer.getBirthPlace() == "bogor");
    }

    @Test
    void itShouldGetBirthPlaceAndNotReturnBirthPlace() {
        Customer customer = new Customer();
        customer.setBirthPlace("bogor");
        assertNotEquals("bogor-ciawi", customer.getBirthPlace());
    }

    @Test
    void itShouldGetBirthDateAndReturnBirthDate() {
        Date date = new Date();
        Customer customer = new Customer();
        customer.setBirthDate(date);
        assertTrue(customer.getBirthDate() == date);
    }

    @Test
    void itShouldGetBirthDateAndNotReturnBirthDate() {
        Date date = new Date();
        Customer customer = new Customer();
        customer.setBirthDate(date);
        assertNotEquals("2022-10-10", customer.getBirthDate());
    }

    @Test
    void itShouldGetGenderAndReturnGender() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertTrue(customer.getGender() == "dummy");
    }

    @Test
    void itShouldGetGenderAndNotReturnGender() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertNotEquals("dummies", customer.getGender());
    }

    @Test
    void itGetMaritalStatusAndReturnMaritalStatus() {
        Customer customer = new Customer();
        customer.setMaritalStatus("dummy");
        assertTrue(customer.getMaritalStatus() == "dummy");
    }

    @Test
    void itGetMaritalStatusAndNotReturnMaritalStatus() {
        Customer customer = new Customer();
        customer.setMaritalStatus("dummy");
        assertNotEquals("dummies", customer.getMaritalStatus());
    }

    @Test
    void itShouldGetReligionAndReturnReligion() {
        Customer customer = new Customer();
        customer.setReligion("dummy");
        assertTrue(customer.getReligion() == "dummy");
    }

    @Test
    void itShouldGetReligionAndRNotReturnReligion() {
        Customer customer = new Customer();
        customer.setReligion("dummy");
        assertNotEquals("dummies", customer.getReligion());
    }

    @Test
    void itShouldGetPhoneNumberAndReturnPhoneNumber() {
        Customer customer = new Customer();
        customer.setPhoneNumber("09876");
        assertTrue(customer.getPhoneNumber() == "09876");
    }

    @Test
    void itShouldGetPhoneNumberAndNotReturnPhoneNumber() {
        Customer customer = new Customer();
        customer.setPhoneNumber("09876");
        assertNotEquals("098765", customer.getPhoneNumber());
    }

    @Test
    void itShouldGetAddressAndReturnAddress() {
        Customer customer = new Customer();
        customer.setAddress("dummy");
        assertTrue(customer.getAddress() == "dummy");
    }

    @Test
    void itShouldGetAddressAndNotReturnAddress() {
        Customer customer = new Customer();
        customer.setAddress("dummy");
        assertNotEquals("dummies", customer.getAddress());
    }

    @Test
    void itShouldGetRtAndReturnRt() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertTrue(customer.getGender() == "dummy");
    }

    @Test
    void itShouldGetRtAndNotReturnRt() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertNotEquals("dummies", customer.getGender());
    }

    @Test
    void itShouldGetRwAndReturnRw() {
        Customer customer = new Customer();
        customer.setRw("dummy");
        assertTrue(customer.getRw() == "dummy");
    }

    @Test
    void itShouldGetRwAndNotReturnRw() {
        Customer customer = new Customer();
        customer.setRw("dummy");
        assertNotEquals("dummies", customer.getRw());
    }

    @Test
    void itShouldGetWardAndReturnWard() {
        Customer customer = new Customer();
        customer.setWard("dummy");
        assertTrue(customer.getWard() == "dummy");
    }

    @Test
    void itShouldGetWardAndNotReturnWard() {
        Customer customer = new Customer();
        customer.setWard("dummy");
        assertNotEquals("dummies", customer.getWard());
    }

    @Test
    void itShouldGetDistrictAndReturnDistrict() {
        Customer customer = new Customer();
        customer.setDistrict("dummy");
        assertTrue(customer.getDistrict() == "dummy");
    }

    @Test
    void itShouldGetDistrictAndNotReturnDistrict() {
        Customer customer = new Customer();
        customer.setDistrict("dummy");
        assertNotEquals("dummies", customer.getDistrict());
    }

    @Test
    void itShouldGetCityAndReturnCity() {
        Customer customer = new Customer();
        customer.setCity("dummy");
        assertTrue(customer.getCity() == "dummy");
    }

    @Test
    void itShouldGetCityAndNotReturnCity() {
        Customer customer = new Customer();
        customer.setCity("dummy");
        assertNotEquals("dummies", customer.getCity());
    }

    @Test
    void itShouldGetProvinceAndReturnProvince() {
        Customer customer = new Customer();
        customer.setProvince("dummy");
        assertTrue(customer.getProvince() == "dummy");
    }

    @Test
    void itShouldGetProvinceAndNotReturnProvince() {
        Customer customer = new Customer();
        customer.setProvince("dummy");
        assertNotEquals("dummies", customer.getProvince());
    }


    @Test
    void itShouldGetOfficeLocationAndReturnOfficeLocation() {
        Customer customer = new Customer();
        customer.setOfficeLocation("dummy");
        assertTrue(customer.getOfficeLocation() == "dummy");
    }

    @Test
    void itShouldGetOfficeLocationAndNotReturnOfficeLocation() {
        Customer customer = new Customer();
        customer.setOfficeLocation("dummy");
        assertNotEquals("dummies", customer.getOfficeLocation());
    }

    @Test
    void itShouldGetPostalCodeAndReturnPostalCode() {
        Customer customer = new Customer();
        customer.setPostalCode("dummy");
        assertTrue(customer.getPostalCode() == "dummy");
    }

    @Test
    void itShouldGetPostalCodeAndNotReturnPostalCode() {
        Customer customer = new Customer();
        customer.setPostalCode("dummy");
        assertNotEquals("dummies", customer.getPostalCode());
    }

    @Test
    void itShouldGetOccupationTypeAndReturnOccupationType() {
        Customer customer = new Customer();
        Occupation occupation = new Occupation();
        customer.setOccupationType(occupation);
        assertTrue(customer.getOccupationType() == occupation);
    }

    @Test
    void itShouldGetOccupationTypeAndNotReturnOccupationType() {
        Customer customer = new Customer();
        Occupation occupation = new Occupation();
        customer.setOccupationType(occupation);
        assertNotEquals(occupation.getOccupation(), customer.getOccupationType() );
    }

    @Test
    void itShouldGetSupportingDocumentAndReturnSupportingDocument() {
        Customer customer = new Customer();
        List<SupportingDocument> supportingDocumentList = new ArrayList<>();
        customer.setSupportingDocument(supportingDocumentList);
        assertTrue(customer.getSupportingDocument() == supportingDocumentList);
    }

    @Test
    void itShouldGetSupportingDocumentAndNotReturnSupportingDocument() {
        Customer customer = new Customer();
        List<SupportingDocument> supportingDocumentList = new ArrayList<>();
        customer.setSupportingDocument(supportingDocumentList);
        assertNotEquals("1234", customer.getSupportingDocument());
    }


    @Test
    void itShouldGetUserIdAndReturnUserId() {
        Customer customer = new Customer();
        AppUser user = new AppUser();
        customer.setUserId(user);
        assertTrue(customer.getUserId() == user);
    }

    @Test
    void itShouldGetUserIdAndNotReturnUserId() {
        Customer customer = new Customer();
        AppUser user = new AppUser();
        customer.setUserId(user);
        assertNotEquals("dummy", customer.getUserId());
    }

    @Test
    void itShouldGetIsDeleteAndReturnIsDelete() {
        Customer customer = new Customer();
        customer.setIsDelete(true);
        assertTrue(customer.getIsDelete() == true);
    }

    @Test
    void itShouldGetIsDeleteAndNotReturnIsDelete() {
        Customer customer = new Customer();
        customer.setIsDelete(true);
        assertNotEquals("dummy", customer.getIsDelete());
    }

    @Test
    void itShouldSetCustomerId() {
        Customer customer = new Customer();
        customer.setCustomerId("12345");
        assertTrue(customer.getCustomerId() == "12345");
    }

    @Test
    void itShouldNotSetCustomerId() {
        Customer customer = new Customer();
        customer.setCustomerId("12345");
        assertNotEquals("1234", customer.getCustomerId());
    }

    @Test
    void itShouldSetNik() {
        Customer customer = new Customer();
        customer.setNik("123456789");
        assertTrue(customer.getNik() == "123456789");
    }

    @Test
    void itShouldNotSetNik() {
        Customer customer = new Customer();
        customer.setNik("123456789");
        assertNotEquals("12345678", customer.getNik());
    }

    @Test
    void itShouldSetEmail() {
        Customer customer = new Customer();
        customer.setEmail("dummy@gmail.com");
        assertTrue(customer.getEmail() == "dummy@gmail.com");
    }

    @Test
    void itShouldNotSetEmail() {
        Customer customer = new Customer();
        customer.setEmail("dummy@gmail.com");
        assertNotEquals("dummies@gmail.com", customer.getEmail());
    }

    @Test
    void itShouldSetFullName() {
        Customer customer = new Customer();
        customer.setFullName("dummy");
        assertTrue(customer.getFullName() == "dummy");
    }

    @Test
    void itShouldNotSetFullName() {
        Customer customer = new Customer();
        customer.setFullName("dummy");
        assertNotEquals("dummies", customer.getFullName());
    }

    @Test
    void itShouldSetBirthPlace() {
        Customer customer = new Customer();
        customer.setBirthPlace("bogor");
        assertTrue(customer.getBirthPlace() == "bogor");
    }

    @Test
    void itShouldNotSetBirthPlace() {
        Customer customer = new Customer();
        customer.setBirthPlace("bogor");
        assertNotEquals("bogor-ciawi", customer.getBirthPlace());
    }

    @Test
    void itShouldSetBirthDate() {
        Date date = new Date();
        Customer customer = new Customer();
        customer.setBirthDate(date);
        assertTrue(customer.getBirthDate() == date);
    }

    @Test
    void itShouldNotSetBirthDate() {
        Date date = new Date();
        Customer customer = new Customer();
        customer.setBirthDate(date);
        assertNotEquals("2022-10-10", customer.getBirthDate());
    }

    @Test
    void itShouldSetGender() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertTrue(customer.getGender() == "dummy");
    }

    @Test
    void itShouldNotSetGender() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertNotEquals("dummies", customer.getGender());
    }

    @Test
    void itShouldSetMaritalStatus() {
        Customer customer = new Customer();
        customer.setMaritalStatus("dummy");
        assertTrue(customer.getMaritalStatus() == "dummy");
    }

    @Test
    void itShouldNotSetMaritalStatus() {
        Customer customer = new Customer();
        customer.setMaritalStatus("dummy");
        assertNotEquals("dummies", customer.getMaritalStatus());
    }

    @Test
    void itShouldSetReligion() {
        Customer customer = new Customer();
        customer.setReligion("dummy");
        assertTrue(customer.getReligion() == "dummy");
    }

    @Test
    void itShouldNotSetReligion() {
        Customer customer = new Customer();
        customer.setReligion("dummy");
        assertNotEquals("dummies", customer.getReligion());
    }

    @Test
    void itShouldSetPhoneNumber() {
        Customer customer = new Customer();
        customer.setPhoneNumber("09876");
        assertTrue(customer.getPhoneNumber() == "09876");
    }

    @Test
    void itShouldNotSetPhoneNumber() {
        Customer customer = new Customer();
        customer.setPhoneNumber("09876");
        assertNotEquals("098765", customer.getPhoneNumber());
    }

    @Test
    void itShouldSetAddress() {
        Customer customer = new Customer();
        customer.setAddress("dummy");
        assertTrue(customer.getAddress() == "dummy");
    }

    @Test
    void itShouldNotSetAddress() {
        Customer customer = new Customer();
        customer.setAddress("dummy");
        assertNotEquals("dummies", customer.getAddress());
    }

    @Test
    void itShouldSetRt() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertTrue(customer.getGender() == "dummy");
    }

    @Test
    void itShouldNotSetRt() {
        Customer customer = new Customer();
        customer.setGender("dummy");
        assertNotEquals("dummies", customer.getGender());
    }

    @Test
    void itShouldSetRw() {
        Customer customer = new Customer();
        customer.setRw("dummy");
        assertTrue(customer.getRw() == "dummy");
    }

    @Test
    void itShouldNotSetRw() {
        Customer customer = new Customer();
        customer.setRw("dummy");
        assertNotEquals("dummies", customer.getRw());
    }

    @Test
    void itShouldSetWard() {
        Customer customer = new Customer();
        customer.setWard("dummy");
        assertTrue(customer.getWard() == "dummy");
    }

    @Test
    void itShouldNotSetWard() {
        Customer customer = new Customer();
        customer.setWard("dummy");
        assertNotEquals("dummies", customer.getWard());
    }

    @Test
    void itShouldSetDistrict() {
        Customer customer = new Customer();
        customer.setDistrict("dummy");
        assertTrue(customer.getDistrict() == "dummy");
    }

    @Test
    void itShouldNotSetDistrict() {
        Customer customer = new Customer();
        customer.setDistrict("dummy");
        assertNotEquals("dummies", customer.getDistrict());
    }

    @Test
    void itShouldSetCity() {
        Customer customer = new Customer();
        customer.setCity("dummy");
        assertTrue(customer.getCity() == "dummy");
    }

    @Test
    void itShouldNotSetCity() {
        Customer customer = new Customer();
        customer.setCity("dummy");
        assertNotEquals("dummies", customer.getCity());
    }

    @Test
    void itShouldSetProvince() {
        Customer customer = new Customer();
        customer.setProvince("dummy");
        assertTrue(customer.getProvince() == "dummy");
    }

    @Test
    void itShouldNotSetProvince() {
        Customer customer = new Customer();
        customer.setProvince("dummy");
        assertNotEquals("dummies", customer.getProvince());
    }

    @Test
    void itShouldSetOfficeLocation() {
        Customer customer = new Customer();
        customer.setOfficeLocation("dummy");
        assertTrue(customer.getOfficeLocation() == "dummy");
    }

    @Test
    void itShouldNotSetOfficeLocation() {
        Customer customer = new Customer();
        customer.setOfficeLocation("dummy");
        assertNotEquals("dummies", customer.getOfficeLocation());
    }

    @Test
    void itShouldSetPostalCode() {
        Customer customer = new Customer();
        customer.setPostalCode("dummy");
        assertTrue(customer.getPostalCode() == "dummy");
    }

    @Test
    void itShouldNotSetPostalCode() {
        Customer customer = new Customer();
        customer.setPostalCode("dummy");
        assertNotEquals("dummies", customer.getPostalCode());
    }

    @Test
    void itShouldSetOccupationType() {
        Customer customer = new Customer();
        Occupation occupation = new Occupation();
        customer.setOccupationType(occupation);
        assertTrue(customer.getOccupationType() == occupation);
    }

    @Test
    void itShouldNotSetOccupationType() {
        Customer customer = new Customer();
        Occupation occupation = new Occupation();
        customer.setOccupationType(occupation);
        assertNotEquals(occupation.getOccupation(), customer.getOccupationType() );
    }

    @Test
    void itShouldSetSupportingDocument() {
        Customer customer = new Customer();
        List<SupportingDocument> supportingDocumentList = new ArrayList<>();
        customer.setSupportingDocument(supportingDocumentList);
        assertTrue(customer.getSupportingDocument() == supportingDocumentList);
    }

    @Test
    void itShouldNotSetSupportingDocument() {
        Customer customer = new Customer();
        List<SupportingDocument> supportingDocumentList = new ArrayList<>();
        customer.setSupportingDocument(supportingDocumentList);
        assertNotEquals("1234", customer.getSupportingDocument());
    }

    @Test
    void itShouldSetUserId() {
        Customer customer = new Customer();
        AppUser user = new AppUser();
        customer.setUserId(user);
        assertTrue(customer.getUserId() == user);
    }

    @Test
    void itShouldNotSetUserId() {
        Customer customer = new Customer();
        AppUser user = new AppUser();
        customer.setUserId(user);
        assertNotEquals("dummy", customer.getUserId());
    }

    @Test
    void itShouldSetIsDelete() {
        Customer customer = new Customer();
        customer.setIsDelete(true);
        assertTrue(customer.getIsDelete() == true);
    }

    @Test
    void itShouldNotSetIsDelete() {
        Customer customer = new Customer();
        customer.setIsDelete(true);
        assertNotEquals("dummy", customer.getIsDelete());
    }
}