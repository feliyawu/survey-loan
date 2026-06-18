package com.example.survey.specification;

import com.example.survey.dto.CustomerSearchDTO;
import com.example.survey.dto.TransactionSearchDTO;
import com.example.survey.entity.Customer;
import com.example.survey.entity.Transaction;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TransactionSpecification {

    public static Specification<Transaction> getSpecification(TransactionSearchDTO transactionSearchDTO){
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(transactionSearchDTO.getNik()!= null){
                Predicate customerNik = criteriaBuilder.like(criteriaBuilder.lower(root.get("customerId").get("nik")), "%" + transactionSearchDTO.getNik().toLowerCase() + "%");
                predicates.add(customerNik);
            }
            if(transactionSearchDTO.getFullName() != null){
                Predicate customerName = criteriaBuilder.like(criteriaBuilder.lower(root.get("customerId").get("fullName")), "%" + transactionSearchDTO.getFullName().toLowerCase() + "%");
                predicates.add(customerName);
            }
            if(transactionSearchDTO.getDelete()!= null){
                Predicate isSurvey = criteriaBuilder.equal(root.get("isDelete"), transactionSearchDTO.getDelete());
                predicates.add(isSurvey);
            }

            Predicate[] arrayPredicates = predicates.toArray(new Predicate[0]);
            return criteriaBuilder.and(arrayPredicates);
        });
    }
}
