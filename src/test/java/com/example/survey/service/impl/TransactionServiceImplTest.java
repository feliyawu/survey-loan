package com.example.survey.service.impl;

import com.example.survey.entity.Transaction;
import com.example.survey.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class TransactionServiceImplTest {

    @Mock
    private TransactionRepository transactionRepository;
    @InjectMocks
    private TransactionServiceImpl transactionService;
    private Transaction transactionMock;

    @BeforeEach
    void setUp(){
        transactionMock = new Transaction();
        transactionMock.setTrxId("123");
        transactionMock.setTrxDate(new Date());
        transactionMock.setNominalCredit(3000d);
    }

    @Test
    void getAllTrxPerPage() {
    }

    @Test
    void getAllTrxByCustomerNik() {
    }

    @Test
    void getTrxById() {
        when(transactionRepository.findById(transactionMock.getTrxId())).thenReturn(Optional.of(transactionMock));
        Transaction actualTransaction = transactionService.getTrxById(transactionMock.getTrxId());
        verify(transactionRepository, times(1)).findById(any());
        assertEquals(transactionMock.getTrxId(), actualTransaction.getTrxId());
    }

    @Test
    void updateStatusSurvey() {
        when(transactionRepository.save(transactionMock)).thenReturn(transactionMock);
        Transaction actualTransaction = transactionService.updateStatusSurvey(transactionMock);
        verify(transactionRepository, times(1)).save(any());
        assertEquals(transactionMock.getTrxId(), actualTransaction.getTrxId());
    }
}