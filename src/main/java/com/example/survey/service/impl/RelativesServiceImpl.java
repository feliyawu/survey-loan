package com.example.survey.service.impl;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.entity.Relatives;
import com.example.survey.repository.RelativesRepository;
import com.example.survey.service.RelativesService;
import com.example.survey.utils.exception.DataNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelativesServiceImpl implements RelativesService {

    RelativesRepository relativesRepository;

    @Autowired
    public RelativesServiceImpl(RelativesRepository relativesRepository) {
        this.relativesRepository = relativesRepository;
    }

    @Override
    public Relatives createRelatives(Relatives relatives) {
        return relativesRepository.save(relatives);
    }

    @Override
    public List<Relatives> readAllRelatives() {
        return relativesRepository.findAll();
    }

    @Override
    public Relatives readRelativesById(String id) {
        if(relativesRepository.findById(id).isPresent()){
        return relativesRepository.findById(id).get();
        } else{
            throw new DataNotFoundException(String.format(ResponseMessage.NOT_FOUND, ResponseMessage.RELATIVES, id));
        }
    }

    @Override
    public Relatives updateRelatives(Relatives relatives) {
        return relativesRepository.save(relatives);
    }
}
