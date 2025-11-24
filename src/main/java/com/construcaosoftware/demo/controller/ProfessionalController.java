package com.construcaosoftware.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.construcaosoftware.demo.dtos.ProfessionalDTO;
import com.construcaosoftware.demo.mappers.ProfessionalMapper;
import com.construcaosoftware.demo.service.ProfessionalService;
@RestController
@RequestMapping("/professionals")
public class ProfessionalController {

  @Autowired
  private ProfessionalService professionalService;

  @PostMapping(consumes = "application/json", produces = "application/json")
  public ResponseEntity<ProfessionalDTO> createProfessional(@RequestBody ProfessionalDTO professionalDto) {
    ProfessionalDTO created = professionalService.createProfessional(professionalDto);
    return new ResponseEntity<>(created, HttpStatus.CREATED);
  }

  @GetMapping("/{professionalId}")
  public ResponseEntity<ProfessionalDTO> getProfessional(@PathVariable Long professionalId) {
    ProfessionalDTO professionalDTO = professionalService.getProfessional(professionalId);
    return new ResponseEntity<>(professionalDTO, HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<List<ProfessionalDTO>> getAllProfessionals() {
    List<ProfessionalDTO> professionals = professionalService.getAllProfessionals();
    return new ResponseEntity<>(professionals, HttpStatus.OK);
  }

  @PatchMapping(value = "/{professionalId}", consumes = "application/json", produces = "application/json")
  public ResponseEntity<ProfessionalDTO> updateProfessional(@PathVariable Long professionalId,@RequestBody ProfessionalDTO professionalDto) {
    professionalDto.setProfessionalId(professionalId);
    ProfessionalDTO updated = professionalService.updateProfessional(professionalDto);
    return ResponseEntity.ok(updated);
  }

  @DeleteMapping("/{professionalId}")
  public ResponseEntity<Void> deleteProfessional(@PathVariable Long professionalId) {
    professionalService.deleteProfessional(professionalId);
    return ResponseEntity.noContent().build();
  }
}
