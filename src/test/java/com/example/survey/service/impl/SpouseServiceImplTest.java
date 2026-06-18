package com.example.survey.service.impl;

import com.example.survey.entity.Spouse;
import com.example.survey.entity.SurveyData;
import com.example.survey.repository.SpouseRepository;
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
class SpouseServiceImplTest {

    @Mock
    private SpouseRepository spouseRepository;

    @InjectMocks
    private SpouseServiceImpl spouseService;
    private Spouse spouseMock;

    @BeforeEach
    void setUp(){
        spouseMock = new Spouse();
        spouseMock.setSpouseId("S01");
        spouseMock.setSpouseNik("1234567890");
        spouseMock.setSpouseName("Lolo");
    }

    @Test
    void itShouldCreateSpouseAndReturnSpouse() {
        when(spouseRepository.save(any())).thenReturn(spouseMock);
        Spouse actualSpouse = spouseService.createSpouse(any());
        verify(spouseRepository, times(1)).save(any());
        assertEquals(spouseMock.getSpouseName(), actualSpouse.getSpouseName());
    }

    @Test
    void itShouldReadAllSpouseAndReturnAllSpouse() {
        List<Spouse> spouseListMock = new ArrayList<>();
        spouseListMock.add(spouseMock);
        spouseListMock.add(new Spouse());
        when(spouseRepository.findAll()).thenReturn(spouseListMock);
        List<Spouse> actualSpouseList = spouseService.readAllSpouse();
        verify(spouseRepository, times(1)).findAll();
        assertEquals(spouseListMock.size(), actualSpouseList.size());
    }

    @Test
    void itShouldReadSpouseByIdAndReturnSurveyData() {
        when(spouseRepository.findById(any())).thenReturn(Optional.ofNullable(spouseMock));
        Spouse actualSpouse = spouseService.readSpouseById(any());
        verify(spouseRepository, times(2)).findById(any());
        assertEquals(spouseMock.getSpouseId(), actualSpouse.getSpouseId());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenGetSpouseByIdNotFound(){
        when(spouseRepository.findById(any())).thenReturn(Optional.empty());
        assertThrows(DataNotFoundException.class, () -> spouseService.readSpouseById(null));
    }

    @Test
    void itShouldUpdateSpouseAndReturnSpouse() {
        spouseMock.setSpouseName("Lili");
        when(spouseRepository.save(any())).thenReturn(spouseMock);
        Spouse actualSpouse = spouseService.updateSpouse(spouseMock);
        verify(spouseRepository, times(1)).save(any());
        assertEquals(actualSpouse.getSpouseName(), spouseMock.getSpouseName());
    }
}