package com.example.survey.service.impl;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.entity.SurveyData;
import com.example.survey.repository.SurveyDataRepository;
import com.example.survey.service.SurveyDataService;
import com.example.survey.utils.exception.DataNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SurveyDataServiceImpl implements SurveyDataService {

    SurveyDataRepository surveyDataRepository;

    @Autowired
    public SurveyDataServiceImpl(SurveyDataRepository surveyDataRepository) {
        this.surveyDataRepository = surveyDataRepository;
    }

    @Override
    public SurveyData createSurveyData(SurveyData surveyData) {
        return surveyDataRepository.save(surveyData);
    }

    @Override
    public List<SurveyData> readAllSurveyData() {
        return surveyDataRepository.findAll();
    }

    @Override
    public SurveyData readSurveyDataById(String id) {
        if (surveyDataRepository.findById(id).isPresent()){
            return surveyDataRepository.findById(id).get();
        } else{
            throw new DataNotFoundException(String.format(ResponseMessage.NOT_FOUND, ResponseMessage.SURVEYDATA, id));
        }
    }

    @Override
    public SurveyData updateSurveyData(SurveyData surveyData) {
        return surveyDataRepository.save(surveyData);
    }
}
