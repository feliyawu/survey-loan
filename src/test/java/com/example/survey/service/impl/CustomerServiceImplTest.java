package com.example.survey.service.impl;

import com.example.survey.dto.CustomerDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.shared.Occupation;
import com.example.survey.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;
    @InjectMocks
    private CustomerServiceImpl customerService;
    private Customer customerMock;

    @BeforeEach
    void setUp(){
        customerMock = new Customer();
        customerMock.setCustomerId("001");
        customerMock.setNik("12345");
        customerMock.setFullName("Lily");
        Occupation occupation = new Occupation();
        customerMock.setOccupationType(occupation);
    }

    @Test
    void itShouldReadCustomerByIdAndReturnCustomer() {
        when(customerRepository.findById(customerMock.getCustomerId())).thenReturn(Optional.of(customerMock));
        Customer actualCustomer = customerService.readCustomerById(customerMock.getCustomerId());
        verify(customerRepository, times(1)).findById(customerMock.getCustomerId());
        assertEquals("001", actualCustomer.getCustomerId());
    }

    @Test
    void itShouldReadCustomerByNikAndReturnCustomerDTO() {
        when(customerRepository.findByNik(customerMock.getNik())).thenReturn(Optional.of(customerMock));
        CustomerDTO customerDTO = new CustomerDTO(customerMock);
        CustomerDTO actualCustomer = customerService.readCustomerByNik(customerDTO.getNik());
        verify(customerRepository,times(2)).findByNik(customerMock.getNik());
        assertEquals("12345", actualCustomer.getNik());
    }

    @Test
    void itShouldReadCustomerByNikAndReturnCustomer() {
        when(customerRepository.findByNik(customerMock.getNik())).thenReturn(Optional.of(customerMock));
        Customer actualCustomer = customerService.readCustomer(customerMock.getNik());
        verify(customerRepository, times(1)).findByNik(customerMock.getNik());
        assertEquals("12345", actualCustomer.getNik());
    }
}