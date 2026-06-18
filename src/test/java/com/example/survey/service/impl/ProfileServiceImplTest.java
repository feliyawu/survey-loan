package com.example.survey.service.impl;

import com.example.survey.entity.Profile;
import com.example.survey.repository.ProfileRepository;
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
import static org.mockito.Mockito.when;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class ProfileServiceImplTest {

    @Mock
    private ProfileRepository profileRepository;
    @InjectMocks
    private ProfileServiceImpl profileService;
    private Profile profileMock;

    @BeforeEach
    void setUp() {
        profileMock = new Profile();
        profileMock.setProfileId("123");
        profileMock.setBreadwinner(true);
        profileMock.setLiteracyAbility(false);
    }

    @Test
    void itShouldCreateProfileAndReturnProfile () {
        when(profileRepository.save(any())).thenReturn(profileMock);
        Profile actualProfile = profileService.createProfile(any());
        verify(profileRepository, times(1)).save(any());
        assertEquals(profileMock.getProfileId(), actualProfile.getProfileId());
    }

    @Test
    void itShouldReadAllProfileAndReturnSizeOfListProfile() {
        List<Profile> profileList = new ArrayList<>();
        profileList.add(new Profile());
        when(profileRepository.findAll()).thenReturn(profileList);
        List<Profile> actualProfile = profileService.readAllProfile();
        assertEquals(profileList.size(), actualProfile.size());
    }

    @Test
    void itShouldReadProfileByIdAndReturnProfile() {
        when(profileRepository.findById(profileMock.getProfileId())).thenReturn(Optional.of(profileMock));
        Profile actualProfile = profileService.readProfileById(profileMock.getProfileId());
        verify(profileRepository, times(2)).findById(profileMock.getProfileId());
        assertEquals("123", actualProfile.getProfileId());
    }

    @Test
    void itShouldUpdateProfileAndReturnProfileBreadwinner() {
        profileMock.setBreadwinner(false);
        when(profileRepository.save(any())).thenReturn(profileMock);
        Profile actualProfile = profileService.updateProfile(any());
        verify(profileRepository, times(1)).save(any());
        assertEquals(false, actualProfile.getBreadwinner());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenGetProfileNotFound() {
        when(profileRepository.findById(any())).thenReturn(Optional.empty());
        assertThrows(DataNotFoundException.class, () -> profileService.readProfileById(any()));
    }
}