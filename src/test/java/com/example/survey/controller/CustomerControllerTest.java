package com.example.survey.controller;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.dto.CustomerDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Survey;
import com.example.survey.service.CustomerService;
import com.example.survey.utils.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CustomerControllerTest {

    @MockBean
    private CustomerService customerService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MockMvc mockMvc;
    @Captor
    private ArgumentCaptor<Customer> customerArgumentCaptor;
    private CustomerDTO customer;

    @BeforeEach
    void setUp(){
        customer = new CustomerDTO();
        customer.setCustomerId("123");
        customer.setFullName("Lala");
        customer.setNik("12345");
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "STAFF")
    void itShouldReadCustomerByNikAndReturnStatusOK() throws Exception{
        when(customerService.readCustomerByNik("12345")).thenReturn(customer);
        String message = String.format(ResponseMessage.READ, ResponseMessage.CUSTOMER);
        Response<CustomerDTO> response = new Response<>();
        response.setMessage(message);
        response.setData(customer);
        mockMvc.perform(get("/api/customer/12345")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(customerService, times(1)).readCustomerByNik(any());
    }
}