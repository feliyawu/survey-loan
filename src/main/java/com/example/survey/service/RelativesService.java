package com.example.survey.service;

import com.example.survey.entity.Relatives;

import java.util.List;

public interface RelativesService {
    Relatives createRelatives(Relatives relatives);
    List<Relatives> readAllRelatives();
    Relatives readRelativesById(String id);
    Relatives updateRelatives(Relatives relatives);
}
