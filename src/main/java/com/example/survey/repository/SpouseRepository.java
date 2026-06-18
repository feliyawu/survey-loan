package com.example.survey.repository;

import com.example.survey.entity.Spouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SpouseRepository extends JpaRepository<Spouse, String>, JpaSpecificationExecutor<Spouse> {
}
