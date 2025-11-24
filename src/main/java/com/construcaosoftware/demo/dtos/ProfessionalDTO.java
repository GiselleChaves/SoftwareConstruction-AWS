package com.construcaosoftware.demo.dtos;

import lombok.Data;

@Data
public class ProfessionalDTO {
  private Long professionalId;
  private String firstName;
  private String lastName;
  private String document;
  private String email;
}
