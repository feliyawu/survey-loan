package com.example.survey.service;

import com.example.survey.entity.Profile;

import java.util.List;

public interface ProfileService {
    Profile createProfile(Profile profile);
    List<Profile> readAllProfile();
    Profile readProfileById(String id);
    Profile updateProfile(Profile profile);
}
