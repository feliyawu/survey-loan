package com.example.survey.repository;

import com.example.survey.entity.Survey;
import com.example.survey.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SurveyRepository extends JpaRepository<Survey, String>, JpaSpecificationExecutor<Survey> {
    Optional<Survey> findSurveyByTransaction(Transaction transaction);
}
