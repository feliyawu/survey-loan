package com.example.survey.service.impl;

import com.example.survey.entity.AppUser;
import com.example.survey.entity.Role;
import com.example.survey.repository.AppUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class CustomUserServiceImplTest {

    @Mock
    private AppUserRepository appUserRepository;
    @InjectMocks
    private CustomUserServiceImpl customUserService;
    private AppUser appUserMock;

    @BeforeEach
    void setUp(){
        appUserMock = new AppUser();
        appUserMock.setUserId("dummy");
        appUserMock.setNik("12345");
        appUserMock.setPassword("456");
        List<Role> roleList = new ArrayList<>();
        appUserMock.setRoles(roleList);
        customUserService = new CustomUserServiceImpl(appUserRepository);
    }

    @Test
    void itShouldLoadUserByUsernameAndReturnUserDetails()  {
        when(appUserRepository.findByNik(any(String.class))).thenReturn(Optional.of(appUserMock));
        UserDetails actualUser = customUserService.loadUserByUsername(appUserMock.getNik());
        verify(appUserRepository, times(1)).findByNik(any(String.class));
        assertEquals(appUserMock.getNik(), actualUser.getUsername());
    }
}