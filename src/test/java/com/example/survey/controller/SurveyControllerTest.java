package com.example.survey.controller;

import com.example.survey.constant.ResponseMessage;
import com.example.survey.entity.Survey;
import com.example.survey.entity.SurveyData;
import com.example.survey.service.SurveyService;
import com.example.survey.utils.Response;
import com.example.survey.utils.exception.DataNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SurveyControllerTest {
    @MockBean
    private SurveyService surveyService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private MockMvc mockMvc;
    @Captor
    private ArgumentCaptor<Survey> surveyArgumentCaptor;
    private Survey survey;

    @BeforeEach
    void setUp() {
        survey = new Survey();
        survey.setSurveyId("123");
        survey.setSurveyData(new SurveyData());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"STAFF", "CUSTOMER"})
    void itShouldSubmitSurveyAndReturnStatusCreated() throws Exception {
        when(surveyService.submitSurvey(surveyArgumentCaptor.capture())).thenReturn(survey);
        String message = String.format(ResponseMessage.CREATE, ResponseMessage.SURVEY);
        Response<Survey> response = new Response<>();
        response.setMessage(message);
        response.setData(survey);
        mockMvc.perform(post("/api/survey")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(survey)))
                .andExpect(status().isCreated())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(surveyService, times(1))
                .submitSurvey(surveyArgumentCaptor.capture());
        Survey surveyCapture = surveyArgumentCaptor.getValue();
        assertEquals(survey.getSurveyId(), surveyCapture.getSurveyId());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"STAFF", "CUSTOMER"})
    void itShouldSubmitSurveyFailedAndStatusRequest() throws Exception {
        when(surveyService.submitSurvey(surveyArgumentCaptor.capture())).thenReturn(survey);
        mockMvc.perform(post("/api/profile")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
        verifyNoInteractions(surveyService);
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"STAFF", "CUSTOMER"})
    void itShouldUpdateSurveyAndStatusOk() throws Exception {
        when(surveyService.updateSurvey(any())).thenReturn(survey);
        String message = String.format(ResponseMessage.UPDATE, ResponseMessage.SURVEY);
        Response<Survey> response = new Response<>();
        response.setMessage(message);
        response.setData(survey);
        mockMvc.perform(put("/api/survey")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(survey)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(surveyService, times(1)).updateSurvey(any());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "STAFF")
    void itShouldDeleteSurveyByIdAndResponseOk() throws Exception {
        doNothing().when(surveyService).deleteSurveyByTrxId("123");
        String message = String.format(ResponseMessage.DELETE, ResponseMessage.SURVEY);
        Response<Survey> response = new Response<>();
        response.setMessage(message);
        mockMvc.perform(delete("/api/survey/id/123")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper
                        .writeValueAsString(response)));
        verify(surveyService, times(1)).deleteSurveyByTrxId(any());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "STAFF")
    void itShouldDeleteSurveyByIdFailedAndStatusNotFound() throws Exception {
        doThrow(DataNotFoundException.class).when(surveyService).deleteSurveyByTrxId(any());
        mockMvc.perform(delete("/api/survey/id/123")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
        verify(surveyService, times(1)).deleteSurveyByTrxId(any());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void itShouldReadAllSurveyAndStatusOk() throws Exception {
        List<Survey> surveyList = new ArrayList<>();
        surveyList.add(survey);
        surveyList.add(new Survey());
        when(surveyService.readAllSurvey()).thenReturn(surveyList);
        String message = String.format(ResponseMessage.READ, ResponseMessage.SURVEY);
        Response<List<Survey>> response = new Response<>();
        response.setMessage(message);
        response.setData(surveyList);
        mockMvc.perform(get("/api/survey")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(surveyService, times(1)).readAllSurvey();
        assertEquals(2, surveyList.size());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void itShouldReadSurveyByIdAndStatusOk() throws Exception {
        when(surveyService.readSurveyById("123")).thenReturn(survey);
        String message = String.format(ResponseMessage.READ, ResponseMessage.SURVEY);
        Response<Survey> response = new Response<>();
        response.setMessage(message);
        response.setData(survey);
        mockMvc.perform(get("/api/survey/123")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(surveyService, times(1)).readSurveyById(any(String.class));
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void itShouldReadProfileByIdFailedAndStatusNotFound() throws Exception {
        when(surveyService.readSurveyById("123")).thenThrow(DataNotFoundException.class);
        mockMvc.perform(get("/api/survey/123")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
        verify(surveyService, times(1)).readSurveyById("123");
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = "ADMIN")
    void itShouldReadSurveyByTrxId() throws Exception {
        when(surveyService.getSurveyByTrxId(any(String.class))).thenReturn(Optional.of(survey));
        String message = String.format(ResponseMessage.READ, ResponseMessage.SURVEY);
        Response<Optional<Survey>> response = new Response<>();
        response.setMessage(message);
        response.setData(Optional.of(survey));
        mockMvc.perform(get("/api/survey/id/123")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(response)));
        verify(surveyService, times(1)).getSurveyByTrxId(any(String.class));
    }
}