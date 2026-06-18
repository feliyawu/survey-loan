package com.example.survey.utils;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PageResponseWrapperTest<T> {

    @Test
    void itShouldGetDataAndReturnData() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        List<T> data = new ArrayList<>();
        pageResponseWrapper.setData(data);
        assertTrue(pageResponseWrapper.getData() == data);
    }

    @Test
    void itShouldGetDataAndNotReturnData() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        List<T> data = new ArrayList<>();
        pageResponseWrapper.setData(data);
        assertNotEquals("dummy",pageResponseWrapper.getData());
    }

    @Test
    void itShouldSetDataAndReturnData() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        List<T> data = new ArrayList<>();
        pageResponseWrapper.setData(data);
        assertTrue(pageResponseWrapper.getData() == data);
    }

    @Test
    void itShouldSetDataAndNotReturnData() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        List<T> data = new ArrayList<>();
        pageResponseWrapper.setData(data);
        assertNotEquals("dummy",pageResponseWrapper.getData());
    }

    @Test
    void itShouldGetTotalElementsAndReturnTotalElements() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalElements(12345L);
        assertTrue(pageResponseWrapper.getTotalElements() == 12345L);
    }

    @Test
    void itShouldGetTotalElementsAndNotReturnTotalElements() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalElements(12345L);
        assertNotEquals(1234L, pageResponseWrapper.getTotalElements() );
    }

    @Test
    void itShouldSetTotalElements() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalElements(12345L);
        assertTrue(pageResponseWrapper.getTotalElements() == 12345L);
    }

    @Test
    void itShouldNotSetTotalElements() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalElements(12345L);
        assertNotEquals(1234L, pageResponseWrapper.getTotalElements() );
    }

    @Test
    void itShouldGetTotalPagesAndReturnTotalPages() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalPages(100);
        assertTrue(pageResponseWrapper.getTotalPages() == 100);
    }

    @Test
    void itShouldGetTotalPagesAndNotReturnTotalPages() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalPages(100);
        assertNotEquals(1000, pageResponseWrapper.getTotalPages());
    }

    @Test
    void itShouldSetTotalPages() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalPages(100);
        assertTrue(pageResponseWrapper.getTotalPages() == 100);
    }

    @Test
    void itShouldNotSetTotalPages() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setTotalPages(100);
        assertNotEquals(1000, pageResponseWrapper.getTotalPages());
    }

    @Test
    void itShouldGetPageAndReturnPage() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setPage(100);
        assertTrue(pageResponseWrapper.getPage() == 100);
    }

    @Test
    void itShouldGetPageAndNotReturnPage() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setPage(100);
        assertNotEquals(1000, pageResponseWrapper.getPage());
    }

    @Test
    void itShouldSetPage() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setPage(100);
        assertTrue(pageResponseWrapper.getPage() == 100);
    }

    @Test
    void itShouldNotSetPage() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setPage(100);
        assertNotEquals(1000, pageResponseWrapper.getPage());
    }

    @Test
    void itShouldGetSizeAndReturnSize() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setSize(500);
        assertTrue(pageResponseWrapper.getSize() == 500);
    }

    @Test
    void itShouldGetSizeAndNotReturnSize() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setSize(500);
        assertNotEquals(5000, pageResponseWrapper.getSize());
    }

    @Test
    void itShouldSetSize() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setSize(500);
        assertTrue(pageResponseWrapper.getSize() == 500);
    }

    @Test
    void itShouldNotSetSize() {
        PageResponseWrapper<T> pageResponseWrapper = new PageResponseWrapper<T>();
        pageResponseWrapper.setSize(500);
        assertNotEquals(5000, pageResponseWrapper.getSize());
    }
}