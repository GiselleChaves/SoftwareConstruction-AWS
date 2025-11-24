package com.construcaosoftware.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.construcaosoftware.demo.entity.ProfessionalEntity;

@Repository
public interface ProfessionalRepository extends JpaRepository<ProfessionalEntity, Long> {

}
