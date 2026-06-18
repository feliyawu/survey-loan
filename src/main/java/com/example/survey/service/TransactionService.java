package com.example.survey.service;

import com.example.survey.dto.TransactionSearchDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TransactionService {
    Page<Transaction> getAllTrxPerPage(Pageable pageable, TransactionSearchDTO transactionSearchDTO);
    Page<TransactionSearchDTO> getAllTrxByCustomerNik(String nik, Pageable pageable);
    Transaction getTrxById(String trxId);
    Transaction updateStatusSurvey(Transaction transaction);
}
