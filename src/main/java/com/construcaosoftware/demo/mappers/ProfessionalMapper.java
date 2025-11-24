package com.construcaosoftware.demo.mappers;

import java.util.Optional;

import org.mapstruct.Mapper;

import com.construcaosoftware.demo.dtos.ProfessionalDTO;
import com.construcaosoftware.demo.entity.ProfessionalEntity;

@Mapper(componentModel = "spring")
public interface ProfessionalMapper {

  ProfessionalDTO toDTO(ProfessionalEntity professionalEntity);
  ProfessionalEntity toEntity(ProfessionalDTO professionalDTO);
  ProfessionalDTO toDTO(Optional<ProfessionalEntity> byId);
}