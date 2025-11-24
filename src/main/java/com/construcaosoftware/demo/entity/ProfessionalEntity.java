package com.construcaosoftware.demo.entity;

import java.util.List;

import org.hibernate.annotations.ManyToAny;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "professionals")
public class ProfessionalEntity {

  @Id
  @GeneratedValue
  private Long professionalId;
  @NonNull
  private String firstName;
  @NonNull
  private String lastName;
  @NonNull
  private String document;
  @NonNull
  private String email;

  @ManyToOne
  @JoinColumn(name = "userId")
  private UserEntity userId; //vincula o usuario ao profissional

  @ManyToMany
  @JoinTable(
      name = "professional_services",
      joinColumns = @JoinColumn(name = "professionalId"),
      inverseJoinColumns = @JoinColumn(name = "serviceId")
  )
  private List<ServiceEntity> services;
}
