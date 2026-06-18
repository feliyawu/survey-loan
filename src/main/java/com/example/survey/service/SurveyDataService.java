package com.example.survey.service;

import com.example.survey.entity.SurveyData;

import java.util.List;

public interface SurveyDataService {
    SurveyData createSurveyData(SurveyData surveyData);
    List<SurveyData> readAllSurveyData();
    SurveyData readSurveyDataById(String id);
    SurveyData updateSurveyData(SurveyData surveyData);
}
