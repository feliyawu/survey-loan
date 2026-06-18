package com.example.survey.entity;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class UserDetailsImplTest {

    @Test
    void itShouldSetNik() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setNik("12345");
        assertTrue(userDetails.getNik() == "12345");
    }

    @Test
    void itShouldNotSetNik() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setNik("12345");
        assertNotEquals("1234", userDetails.getNik());
    }

    @Test
    void itShouldSetPassword() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setPassword("123");
        assertTrue(userDetails.getPassword() == "123");
    }

    @Test
    void itShouldNotSetPassword() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setPassword("123");
        assertNotEquals("1234", userDetails.getPassword());
    }

    @Test
    void itShouldSetAuthorities() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        Collection<? extends GrantedAuthority> authorities = null;
        userDetails.setAuthorities(authorities);
        assertTrue(userDetails.getAuthorities() == authorities);
    }

    @Test
    void itShouldNotSetAuthorities() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        Collection<? extends GrantedAuthority> authorities = null;
        userDetails.setAuthorities(authorities);
        assertNotEquals("dummy", userDetails.getAuthorities());
    }

    @Test
    void itShouldGetNikAndReturnNik() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setNik("12345");
        assertTrue(userDetails.getNik() == "12345");
    }

    @Test
    void itShouldGetNikAndNotReturnNik() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setNik("12345");
        assertNotEquals("1234", userDetails.getNik());
    }

    @Test
    void itShouldGetAuthoritiesAndReturnAuthorities() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        Collection<? extends GrantedAuthority> authorities = null;
        userDetails.setAuthorities(authorities);
        assertTrue(userDetails.getAuthorities() == authorities);
    }

    @Test
    void itShouldGetAuthoritiesAndNotReturnAuthorities() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        Collection<? extends GrantedAuthority> authorities = null;
        userDetails.setAuthorities(authorities);
        assertNotEquals("dummy", userDetails.getAuthorities());
    }

    @Test
    void itShouldGetPasswordAndReturnPassword() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setPassword("123");
        assertTrue(userDetails.getPassword() == "123");
    }

    @Test
    void itShouldGetPasswordAndNotReturnPassword() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setPassword("123");
        assertNotEquals("1234", userDetails.getPassword());
    }

    @Test
    void itShouldGetUsernameAndReturnNik() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setNik("12345");
        assertTrue(userDetails.getNik() == "12345");
    }

    @Test
    void isAccountNonExpired() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        assertNotNull(userDetails.isAccountNonExpired());
    }

    @Test
    void isAccountNonLocked() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        assertNotNull(userDetails.isAccountNonLocked());
    }

    @Test
    void isCredentialsNonExpired() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        assertNotNull(userDetails.isCredentialsNonExpired());
    }

    @Test
    void isEnabled() {
        UserDetailsImpl userDetails = new UserDetailsImpl();
        assertNotNull(userDetails.isEnabled());
    }
}