package com.example.survey.repository;

import com.example.survey.dto.UserDTO;
import com.example.survey.entity.AppUser;
import com.example.survey.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String>, JpaSpecificationExecutor<Customer> {
    Optional<Customer> findByNik(String nik);
    Customer findCustomerByUserId(AppUser appUser);
}
