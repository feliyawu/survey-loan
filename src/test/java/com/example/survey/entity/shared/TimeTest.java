package com.example.survey.entity.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimeTest {

    @Test
    void itShouldGetTimeIdAndReturnTimeId() {
        Time time = new Time();
        time.setTimeId("12345");
        assertTrue(time.getTimeId() == "12345");
    }

    @Test
    void itShouldGetTimeIdAndNotReturnTimeId() {
        Time time = new Time();
        time.setTimeId("12345");
        assertNotEquals("1234", time.getTimeId());
    }

    @Test
    void itShouldGetTimeAndReturnTime() {
        Time time = new Time();
        time.setTime("2022-10-10");
        assertTrue(time.getTime() == "2022-10-10");
    }

    @Test
    void itShouldGetTimeAndNotReturnTime() {
        Time time = new Time();
        time.setTime("2022-10-10");
        assertNotEquals("2022-10-11", time.getTime());
    }

    @Test
    void itShouldSetTimeId() {
        Time time = new Time();
        time.setTimeId("12345");
        assertTrue(time.getTimeId() == "12345");
    }

    @Test
    void itShouldNotSetTimeId() {
        Time time = new Time();
        time.setTimeId("12345");
        assertNotEquals("1234", time.getTimeId());
    }

    @Test
    void itShouldSetTime() {
        Time time = new Time();
        time.setTime("2022-10-10");
        assertTrue(time.getTime() == "2022-10-10");
    }

    @Test
    void itShouldNotSetTime() {
        Time time = new Time();
        time.setTime("2022-10-10");
        assertNotEquals("2022-10-11", time.getTime());
    }
}