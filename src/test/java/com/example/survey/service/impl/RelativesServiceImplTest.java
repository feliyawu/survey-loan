package com.example.survey.service.impl;

import com.example.survey.entity.Relatives;
import com.example.survey.repository.RelativesRepository;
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
class RelativesServiceImplTest {
    @Mock
    private RelativesRepository relativesRepository;
    @InjectMocks
    private RelativesServiceImpl relativesService;
    private Relatives relativesMock;

    @BeforeEach
    void setUp() {
        relativesMock = new Relatives();
        relativesMock.setRelativesId("123");
        relativesMock.setRelativesName("dummy");
    }

    @Test
    void itShouldCreateRelativesAndReturnRelatives() {
        when(relativesRepository.save(any())).thenReturn(relativesMock);
        Relatives actualRelatives = relativesService.createRelatives(any());
        verify(relativesRepository, times(1)).save(any());
        assertEquals(relativesMock.getRelativesId(), actualRelatives.getRelativesId());
    }

    @Test
    void itShouldReadAllRelativesAndReturnSizeOfListRelatives() {
        List<Relatives> relativesList = new ArrayList<>();
        relativesList.add(new Relatives());
        when(relativesRepository.findAll()).thenReturn(relativesList);
        List<Relatives> actualRelatives = relativesService.readAllRelatives();
        assertEquals(relativesList.size(), actualRelatives.size());
    }

    @Test
    void itShouldReadRelativesByIdAndReturnRelatives() {
        when(relativesRepository.findById(relativesMock.getRelativesId())).thenReturn(Optional.of(relativesMock));
        Relatives actualRelatives = relativesService.readRelativesById(relativesMock.getRelativesId());
        verify(relativesRepository, times(2)).findById(relativesMock.getRelativesId());
        assertEquals("123", actualRelatives.getRelativesId());
    }

    @Test
    void itShouldUpdateRelativesAndReturnRelativesName() {
        relativesMock.setRelativesName("dummy");
        when(relativesRepository.save(any())).thenReturn(relativesMock);
        Relatives actualRelatives = relativesService.updateRelatives(any());
        verify(relativesRepository, times(1)).save(any());
        assertEquals("dummy", actualRelatives.getRelativesName());
    }

    @Test
    void itShouldThrowDataNotFoundExceptionWhenGetRelativesNotFound() {
        when(relativesRepository.findById(any())).thenReturn(Optional.empty());
        assertThrows(DataNotFoundException.class, () -> relativesService.readRelativesById(any()));
    }
}