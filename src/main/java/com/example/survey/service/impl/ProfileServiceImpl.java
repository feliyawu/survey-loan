package com.example.survey.service.impl;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.entity.Profile;
import com.example.survey.repository.ProfileRepository;
import com.example.survey.service.ProfileService;
import com.example.survey.utils.exception.DataNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {

    ProfileRepository profileRepository;

    @Autowired
    public ProfileServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public Profile createProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    @Override
    public List<Profile> readAllProfile() {
        return profileRepository.findAll();
    }

    @Override
    public Profile readProfileById(String id) {
        if(profileRepository.findById(id).isPresent()){
            return profileRepository.findById(id).get();
        } else{
            throw new DataNotFoundException(String.format(ResponseMessage.NOT_FOUND, ResponseMessage.PROFILE, id));
        }
    }

    @Override
    public Profile updateProfile(Profile profile) {
        return profileRepository.save(profile);
    }
}
