package com.example.survey.service;

import com.example.survey.dto.CustomerDTO;
import com.example.survey.dto.CustomerSearchDTO;
import com.example.survey.dto.UserDTO;
import com.example.survey.entity.AppUser;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    Customer readCustomerById(String id);
    CustomerDTO readCustomerByNik(String nik);
    Customer readCustomer(String nik);
    Customer findCustomerByAppUser(AppUser appUser);
}
