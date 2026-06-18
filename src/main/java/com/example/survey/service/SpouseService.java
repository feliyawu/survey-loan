package com.example.survey.service;

import com.example.survey.entity.Spouse;

import java.util.List;

public interface SpouseService {
    Spouse createSpouse(Spouse spouse);
    List<Spouse> readAllSpouse();
    Spouse readSpouseById(String id);
    Spouse updateSpouse(Spouse spouse);
}
