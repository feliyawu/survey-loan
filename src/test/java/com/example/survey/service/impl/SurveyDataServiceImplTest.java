package com.example.survey.service.impl;

import com.example.survey.entity.SurveyData;
import com.example.survey.repository.SurveyDataRepository;
import com.example.survey.utils.exception.DataNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class SurveyDataServiceImplTest {

    @Mock
    private SurveyDataRepository surveyDataRepository;

    @InjectMocks
    private SurveyDataServiceImpl surveyDataService;
    private SurveyData surveyDataMock;

    @BeforeEach
    void setUp(){
        surveyDataMock = new SurveyData();
        surveyDataMock.setSurveyDataId("01A");
        surveyDataMock.setMothersMaidenName("Lisa");
        surveyDataMock.setLatestEducationalLevel("S1");
    }

    @Test
    void itShouldCreateSurveyDataAndReturnSurveyData() {
        when(surveyDataRepository.save(any())).thenReturn(surveyDataMock);
        SurveyData actualSurveyData = surveyDataService.createSurveyData(any());
        verify(surveyDataRepository, times(1)).save(any());
        assertEquals(surveyDataMock.getMothersMaidenName(), actualSurveyData.getMothersMaidenName());
    }

    @Test
    void itShouldReadAllSurveyDataAndReturnAllSurveyData() {
        List<SurveyData> surveyDataListMock = new ArrayList<>();
        surveyDataListMock.add(surveyDataMock);
        surveyDataListMock.add(new SurveyData());
        when(surveyDataRepository.findAll()).thenReturn(surveyDataListMock);
        List<SurveyData> actualSurveyDataList = surveyDataService.readAllSurveyData();
        verify(surveyDataRepository, times(1)).findAll();
        assertEquals(surveyDataListMock.size(), actualSurveyDataList.size());
    }

    @Test
    void itShouldReadSurveyDataByIdAndReturnSurveyData() {
        when(surveyDataRepository.findById(any())).thenReturn(Optional.ofNullable(surveyDataMock));
        SurveyData actualSurveyData = surveyDataService.readSurveyDataById(any());
        verify(surveyDataRepository, times(2)).findById(any());
        assertEquals(surveyDataMock.getSurveyDataId(), actualSurveyData.getSurveyDataId());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenGetSurveyDataByIdNotFound(){
        when(surveyDataRepository.findById(any())).thenReturn(Optional.empty());
        assertThrows(DataNotFoundException.class, () -> surveyDataService.readSurveyDataById(null));
    }

    @Test
    void itShouldUpdateSurveyDataAndReturnSurveyData() {
        surveyDataMock.setMothersMaidenName("Mona");
        when(surveyDataRepository.save(any())).thenReturn(surveyDataMock);
        SurveyData actualSurveyData = surveyDataService.updateSurveyData(surveyDataMock);
        verify(surveyDataRepository, times(1)).save(any());
        assertEquals(actualSurveyData.getMothersMaidenName(), surveyDataMock.getMothersMaidenName());
    }
}