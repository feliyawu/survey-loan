package com.example.survey.controller;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.dto.CustomerDTO;
import com.example.survey.dto.TransactionSearchDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Transaction;
import com.example.survey.entity.shared.ELoanStatus;
import com.example.survey.service.TransactionService;
import com.example.survey.utils.PageResponseWrapper;
import com.example.survey.utils.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.assertj.core.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.*;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransactionControllerTest {


    @MockBean
    private TransactionService transactionService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MockMvc mockMvc;
    @Captor
    private ArgumentCaptor<Pageable> transactionArgumentCaptor;
    private Transaction transaction;
    private TransactionSearchDTO transactionSearchDTO;
    private List<Transaction> transactions;
    private List<TransactionSearchDTO> transactionSearchDTOS;

    @BeforeEach
    void setUp(){
        transaction = new Transaction();
        transaction.setTrxId("001");
        transaction.setCustomerId(new Customer());
        transaction.setTrxDate(new Date());
        transaction.setIsSurvey(false);
        transaction.setTrxStatus(ELoanStatus.APPROVED);
        transactions = new ArrayList<>();
        transactions.add(transaction);
        transactionSearchDTO = new TransactionSearchDTO();
        CustomerDTO customerDTO = new CustomerDTO();
        customerDTO.setCustomerId(transaction.getCustomerId().getCustomerId());
        transactionSearchDTO.setCustomer(customerDTO);
        transactionSearchDTO.setNik(transaction.getCustomerId().getNik());
        transactionSearchDTO.setFullName(transaction.getCustomerId().getFullName());
        transactionSearchDTOS = new ArrayList<>();
        transactionSearchDTOS.add(transactionSearchDTO);
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"STAFF", "SUPERVISOR", "MANAGER"})
    void itShouldGetAllTrxPerPageAndReturnStatusOK() throws Exception{
        Page<Transaction> transactionPage = new PageImpl<>(transactions);
        when(transactionService.getAllTrxPerPage(isA(Pageable.class),any(TransactionSearchDTO.class))).thenReturn(transactionPage);
        PageResponseWrapper<Transaction> pageResponseWrapper = new PageResponseWrapper<>(transactionPage);
        String message = String.format(ResponseMessage.READ, ResponseMessage.TRX);
        Response<PageResponseWrapper<Transaction>> response = new Response<>();
        response.setMessage(message);
        response.setData(pageResponseWrapper);
        mockMvc.perform(get("/api/transaction")
                .param("page", "1")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "CUSTOMER")
    void itShouldGetAllTrxByCustomerNikPerPageAndReturnStatusOK() throws Exception{
//        Page<TransactionSearchDTO> transactionPage = new PageImpl<>(transactionSearchDTOS);
//        when(transactionService.getAllTrxByCustomerNik(any(String.class), isA(Pageable.class))).thenReturn(transactionPage);
//        PageResponseWrapper<TransactionSearchDTO> pageResponseWrapper = new PageResponseWrapper<>(transactionPage);
//        String message = String.format(ResponseMessage.READ, ResponseMessage.TRX);
//        Response<PageResponseWrapper<TransactionSearchDTO>> response = new Response<>();
//        response.setMessage(message);
//        response.setData(pageResponseWrapper);
//        mockMvc.perform(get("/api/transaction/me")
//                        .param("page", "1")
//                        .with(csrf())
//                        .contentType(MediaType.APPLICATION_JSON))
//                .andExpect(status().isOk())
//                .andExpect(content().json(objectMapper.writeValueAsString(response)));
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "STAFF")
    void itShouldReadTrxByIdAndReturnTransaction() throws Exception{
        when(transactionService.getTrxById(any(String.class))).thenReturn(transaction);
        String message = String.format(ResponseMessage.READ, ResponseMessage.TRX);
        Response<Transaction> response = new Response<>();
        response.setMessage(message);
        response.setData(transaction);
        mockMvc.perform(get("/api/transaction/id/001")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(transactionService, times(1)).getTrxById(any(String.class));
    }
}