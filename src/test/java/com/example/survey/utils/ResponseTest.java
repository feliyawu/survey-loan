package com.example.survey.utils;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResponseTest<T> {

    @Test
    void itShouldGetMessageAndReturnMessage() {
        Response<T> response = new Response<>();
        response.setMessage("dummy");
        assertTrue(response.getMessage() == "dummy");
    }

    @Test
    void itShouldGetMessageAndNotReturnMessage() {
        Response<T> response = new Response<>();
        response.setMessage("dummy");
        assertNotEquals("dummies", response.getMessage());
    }

    @Test
    void itShouldSetMessage() {
        Response<T> response = new Response<>();
        response.setMessage("dummy");
        assertTrue(response.getMessage() == "dummy");
    }

    @Test
    void itShouldNotSetMessage() {
        Response<T> response = new Response<>();
        response.setMessage("dummy");
        assertNotEquals("dummies", response.getMessage());
    }

    @Test
    void itShouldGetDataAndReturnData() {
        Response<T> response = new Response<>();
        T data = (T) "dummy";
        response.setData(data);
        assertTrue(response.getData() == data);
    }

    @Test
    void itShouldGetDataAndNotReturnData() {
        Response<T> response = new Response<>();
        T data = (T) "dummy";
        response.setData(data);
        assertNotEquals("dummies", response.getData());
    }

    @Test
    void itShouldSetData() {
        Response<T> response = new Response<>();
        T data = (T) "dummy";
        response.setData(data);
        assertTrue(response.getData() == data);
    }

    @Test
    void itShouldNotSetData() {
        Response<T> response = new Response<>();
        T data = (T) "dummy";
        response.setData(data);
        assertNotEquals("dummies", response.getData());
    }

    @Test
    void itShouldtestSetData() {
        Response<T> response = new Response<>();
        List<T> data = new ArrayList<>();
        response.setData(data);
        assertTrue(response.getData() == data);
    }

    @Test
    void itShouldNotTestSetData() {
        Response<T> response = new Response<>();
        List<T> data = new ArrayList<>();
        response.setData(data);
        assertNotEquals("dummies", response.getData());
    }
}