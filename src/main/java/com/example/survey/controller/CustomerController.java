package com.example.survey.controller;

import com.example.survey.constant.ApiUrlConstant;
import com.example.survey.constant.ResponseMessage;
import com.example.survey.dto.CustomerDTO;
import com.example.survey.dto.CustomerSearchDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Profile;
import com.example.survey.service.CustomerService;
import com.example.survey.utils.PageResponseWrapper;
import com.example.survey.utils.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiUrlConstant.CUSTOMER)
public class CustomerController {
    CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{nik}")
    public ResponseEntity<Response<CustomerDTO>> readCustomerByNik(@PathVariable String nik){
        String message = String.format(ResponseMessage.READ, ResponseMessage.CUSTOMER);
        CustomerDTO customerDTO = customerService.readCustomerByNik(nik);
        Response<CustomerDTO> response = new Response<>(message, customerDTO);
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.APPLICATION_JSON)
                .body(response);
    }
}
