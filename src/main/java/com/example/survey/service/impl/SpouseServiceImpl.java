package com.example.survey.service.impl;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.entity.Spouse;
import com.example.survey.repository.SpouseRepository;
import com.example.survey.service.SpouseService;
import com.example.survey.utils.exception.DataNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpouseServiceImpl implements SpouseService {

    SpouseRepository spouseRepository;

    @Autowired
    public SpouseServiceImpl(SpouseRepository spouseRepository) {
        this.spouseRepository = spouseRepository;
    }

    @Override
    public Spouse createSpouse(Spouse spouse) {
        return spouseRepository.save(spouse);
    }

    @Override
    public List<Spouse> readAllSpouse() {
        return spouseRepository.findAll();
    }

    @Override
    public Spouse readSpouseById(String id) {
        if (spouseRepository.findById(id).isPresent()){
            return spouseRepository.findById(id).get();
        } else{
            throw new DataNotFoundException(String.format(ResponseMessage.NOT_FOUND, ResponseMessage.SPOUSE, id));
        }
    }

    @Override
    public Spouse updateSpouse(Spouse spouse) {
        return spouseRepository.save(spouse);
    }
}
