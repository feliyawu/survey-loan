package com.example.survey.service.impl;

import com.example.survey.entity.*;
import com.example.survey.repository.SurveyDataRepository;
import com.example.survey.repository.SurveyRepository;
import com.example.survey.utils.exception.DataNotFoundException;
import org.checkerframework.checker.nullness.Opt;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class SurveyServiceImplTest {

    @Mock
    private SurveyRepository surveyRepository;
    @InjectMocks
    private SurveyServiceImpl surveyService;
    @InjectMocks
    private SurveyDataServiceImpl surveyDataService;
    @InjectMocks
    private SpouseServiceImpl spouseService;
    @InjectMocks
    private RelativesServiceImpl relativesService;
    @InjectMocks
    private ProfileServiceImpl profileService;
    @InjectMocks
    private TransactionServiceImpl transactionService;
    private Survey surveyMock;

    @BeforeEach
    void setUp() {
        surveyMock = new Survey();
        surveyMock.setSurveyId("098");
        surveyMock.setDelete(false);
        SurveyData surveyData = new SurveyData("123");
        Spouse spouse = new Spouse("234");
        surveyMock.setSurveyData(surveyData);
        surveyMock.setRelatives(new Relatives());
        surveyMock.setSpouse(spouse);
        surveyMock.setProfile(new Profile());
        surveyMock.setTransaction(new Transaction());
    }

    @Test
    void itShouldSubmitSurveyAndReturnSurvey() {
//        when(surveyRepository.save(surveyMock)).thenReturn(surveyMock);
//        Survey actualSurvey = surveyService.submitSurvey(surveyMock);
//        verify(surveyRepository, times(1)).save(surveyMock);
//        assertEquals("098", actualSurvey.getSurveyId());
    }

    @Test
    void updateSurvey() {
    }

    @Test
    void itShouldDeleteSurveyById() {
//        when(surveyRepository.findById(any())).thenReturn(Optional.of(surveyMock));
//        doNothing().when(surveyRepository).deleteById(surveyMock.getSurveyId());
//        surveyService.deleteSurveyByTrxId(surveyMock.getSurveyId());
//        verify(surveyRepository, times(1)).deleteById(surveyMock.getSurveyId());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenGetSurveyNotFound() {
//        when(surveyRepository.findById(any())).thenReturn(Optional.empty());
//        assertThrows(DataNotFoundException.class, () -> surveyService.deleteSurveyByTrxId(any()));
    }


    @Test
    void itShouldReadAllSurveyAndReturnListOfSurvey() {
        List<Survey> surveys = new ArrayList<>();
        surveys.add(surveyMock);
        surveys.add(new Survey());
        when(surveyRepository.findAll()).thenReturn(surveys);
        List<Survey> actualSurveys = surveyService.readAllSurvey();
        verify(surveyRepository, times(1)).findAll();
        assertEquals(2, actualSurveys.size());
    }

    @Test
    void itShouldReadSurveyByIdAndReturnSurvey() {
//        when(surveyRepository.findById(surveyMock.getSurveyId())).thenReturn(Optional.ofNullable(surveyMock));
//        Survey actualSurvey = surveyService.readSurveyById(surveyMock.getSurveyId());
//        verify(surveyRepository, times(2)).findById(any());
//        assertEquals(surveyMock.getSurveyId(), actualSurvey.getSurveyId());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenReadSurveyByIdNotFound(){
        when(surveyRepository.findById(any())).thenReturn(Optional.empty());
        assertThrows(DataNotFoundException.class, () -> surveyService.readSurveyById(null));
    }

    @Test
    void itShouldGetSurveyByTrxId() {
//        Transaction transactionMock = transactionService.getTrxById(surveyMock.getTransaction().getTrxId());
//        when(surveyRepository.findSurveyByTransaction(transactionMock)).thenReturn(Optional.of(surveyMock));
//        Optional<Survey> actualSurvey = surveyService.getSurveyByTrxId(surveyMock.getTransaction().getTrxId());
//        verify(surveyRepository, times(1)).findSurveyByTransaction(transactionMock);
//        assertEquals(surveyMock.getSurveyId(), actualSurvey.get().getSurveyId());
    }
}