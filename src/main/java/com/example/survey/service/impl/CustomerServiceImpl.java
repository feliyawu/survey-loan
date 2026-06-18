package com.example.survey.service.impl;

import com.example.survey.dto.CustomerDTO;
import com.example.survey.dto.UserDTO;
import com.example.survey.entity.AppUser;
import com.example.survey.entity.Customer;
import com.example.survey.repository.CustomerRepository;
import com.example.survey.service.CustomerService;
import com.example.survey.utils.exception.DataNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    CustomerRepository customerRepository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    @Override
    public Customer readCustomerById(String id) {
        return customerRepository.findById(id).get();
    }
    @Override
    public CustomerDTO readCustomerByNik(String nik) {
        if (customerRepository.findByNik(nik).isPresent()){
            Customer customer = customerRepository.findByNik(nik).get();
            return new CustomerDTO(customer);
        }
        else{
            throw new DataNotFoundException("Error");
        }
    }
    @Override
    public Customer readCustomer(String nik) {
        return customerRepository.findByNik(nik).get();
    }

    @Override
    public Customer findCustomerByAppUser(AppUser appUser) {
        return customerRepository.findCustomerByUserId(appUser);
    }


}
