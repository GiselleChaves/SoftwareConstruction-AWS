package com.construcaosoftware.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.construcaosoftware.demo.dtos.ProfessionalDTO;
import com.construcaosoftware.demo.entity.ProfessionalEntity;
import com.construcaosoftware.demo.mappers.ProfessionalMapper;
import com.construcaosoftware.demo.repository.ProfessionalRepository;

@Service
public class ProfessionalService {

  @Autowired
  private ProfessionalRepository professionalRepository;
  @Autowired
  private ProfessionalMapper professionalMapper;

  public ProfessionalDTO createProfessional(ProfessionalDTO professional) {
    ProfessionalEntity savedProfessional = professionalRepository.save(professionalMapper.toEntity(professional));
    return professionalMapper.toDTO(savedProfessional);
  }

  public Long deleteProfessional(Long professionalId) {
    professionalRepository.deleteById(professionalId);
    return professionalId;
  }

  public ProfessionalDTO updateProfessional (ProfessionalDTO professional) {
    ProfessionalEntity professionalEntity = professionalRepository.findById(professional.getProfessionalId())
        .orElseThrow(() -> new RuntimeException("Professional not found with id " + professional.getProfessionalId()));

    if(professional.getDocument() != null) {
      professionalEntity.setDocument(professional.getDocument());
    }

    if(professional.getEmail() != null) {
      professionalEntity.setEmail(professional.getEmail());
    }

    if(professional.getFirstName() != null) {
      professionalEntity.setFirstName(professional.getFirstName());
    }

    if(professional.getLastName() != null) {
      professionalEntity.setLastName(professional.getLastName());
    }

    professionalRepository.save(professionalEntity);    

    return professionalMapper.toDTO(professionalEntity);
  }

  public ProfessionalDTO getProfessional (Long professionalId) {
    ProfessionalDTO professional = (ProfessionalDTO) professionalMapper.toDTO(professionalRepository.findById(professionalId));
    return professional;
  }

  public List<ProfessionalDTO> getAllProfessionals() {
    List<ProfessionalEntity> professionals = professionalRepository.findAll();
    return professionals.stream()
        .map(professionalMapper::toDTO)
        .toList();
  }

}
